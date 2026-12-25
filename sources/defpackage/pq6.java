package defpackage;

import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import android.os.SystemClock;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.LocationSharingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_readMessageContents;
import org.telegram.tlgen.TLMethod_messages_readMessageContents;
public final class pq6 extends li0 implements r28, uv5, vv5 {
    public static volatile pq6[] S = new pq6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final jv6 K;
    public long L;
    public final ArrayList M;
    public final jv6 N;
    public Boolean O;
    public boolean P;
    public final yv5 Q;
    public final xv5 R;
    public final jv6 a;
    public final ArrayList b;
    public final jv6 c;
    public final jv6 d;
    public final LocationManager e;
    public final nq6 f;
    public final nq6 h;
    public final nq6 n;
    public final mo4 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public pq6(int i) {
        super(i);
        this.a = new jv6();
        this.b = new ArrayList();
        this.c = new jv6();
        this.d = new jv6();
        this.f = new nq6(this, (byte) 0);
        this.h = new nq6(this, (byte) 0);
        this.n = new nq6(this, (byte) 0);
        this.r = new mo4(this, (byte) 14);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new jv6();
        this.M = new ArrayList();
        this.N = new jv6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((z63) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        xv5 onCreateLocationRequest = ((z63) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        lc5 lc5Var = (lc5) onCreateLocationRequest;
        lc5Var.c();
        lc5Var.b();
        lc5Var.a();
        cn.g3(new gq6(this, (byte) 4));
        getMessagesStorage().a.b(new gq6(this, (byte) 0));
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int codePointCount = upperCase.codePointCount(0, upperCase.length());
        if (codePointCount > 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < codePointCount; i++) {
            sb.append(Character.toChars(Character.codePointAt(upperCase, i) - (-127397)));
        }
        return sb.toString();
    }

    public static String c(double d, double d2) {
        if (d2 > 65.0d) {
            return "Arctic Ocean";
        }
        if (d <= -88.0d || d >= 40.0d || d2 <= 0.0d) {
            if (d > -60.0d && d < 20.0d && d2 <= 0.0d) {
                return "Atlantic Ocean";
            }
            if (d2 <= 30.0d && d >= 20.0d && d < 150.0d) {
                return "Indian Ocean";
            }
            if ((d <= 106.0d && d >= -60.0d) || d2 <= 0.0d) {
                if ((d <= 150.0d && d >= -60.0d) || d2 > 0.0d) {
                    return null;
                }
                return "Pacific Ocean";
            }
            return "Pacific Ocean";
        }
        return "Atlantic Ocean";
    }

    public static void d(Location location, int i, cq6 cq6Var) {
        Locale locale;
        Locale locale2;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(cq6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(cq6Var);
        }
        if (location == null) {
            cq6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = uo6.D0().y;
        } catch (Exception unused) {
            locale = uo6.D0().z;
        }
        Locale locale3 = locale;
        if (locale3.getLanguage().contains("en")) {
            locale2 = locale3;
        } else {
            locale2 = Locale.US;
        }
        nv3 nv3Var = Utilities.e;
        mq6 mq6Var = new mq6(locale3, location, i, locale2, cq6Var);
        nv3Var.c(mq6Var, 300L);
        U.put(cq6Var, mq6Var);
    }

    public static int e(Location location) {
        float bearing = location.getBearing();
        if (bearing > 0.0f && bearing < 1.0f) {
            if (bearing < 0.5f) {
                return 360;
            }
            return 1;
        }
        return (int) bearing;
    }

    public static pq6 f(int i) {
        pq6 pq6Var;
        pq6 pq6Var2 = S[i];
        if (pq6Var2 == null) {
            synchronized (pq6.class) {
                pq6Var = S[i];
                if (pq6Var == null) {
                    pq6[] pq6VarArr = S;
                    pq6 pq6Var3 = new pq6(i);
                    pq6VarArr[i] = pq6Var3;
                    pq6Var = pq6Var3;
                }
            }
            return pq6Var;
        }
        return pq6Var2;
    }

    public static int g() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i += f(i2).M.size();
        }
        return i;
    }

    public static void q() {
        try {
            if (!zif.d("android.permission.ACCESS_COARSE_LOCATION") && !zif.d("android.permission.ACCESS_FINE_LOCATION")) {
                LocationSharingService.b();
            } else {
                a.b.startService(new Intent(a.b, LocationSharingService.class));
            }
        } catch (Throwable th) {
            rk4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new a48(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, LocationSharingService.class));
    }

    public final void a(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq6.a(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        int i3 = v28.O4;
        jv6 jv6Var = this.c;
        if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                Long l = (Long) objArr[0];
                long longValue = l.longValue();
                if (i(longValue) && (arrayList2 = (ArrayList) jv6Var.f(longValue)) != null) {
                    ArrayList arrayList3 = (ArrayList) objArr[1];
                    boolean z = false;
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        qh7 qh7Var = (qh7) arrayList3.get(i4);
                        if (qh7Var.O3()) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList2.size()) {
                                    if (qh7.F1(((TLRPC.Message) arrayList2.get(i5)).from_id) == qh7Var.d1()) {
                                        arrayList2.set(i5, qh7Var.k);
                                        break;
                                    }
                                    i5++;
                                } else {
                                    arrayList2.add(qh7Var.k);
                                    break;
                                }
                            }
                            z = true;
                        } else {
                            TLRPC.Message message = qh7Var.k;
                            if (message.action instanceof TLRPC.TL_messageActionGeoProximityReached) {
                                long E0 = qh7.E0(message);
                                if (im3.D(E0)) {
                                    o(0, E0, false);
                                }
                            }
                        }
                    }
                    if (z) {
                        v28.e().k(i3, l, Integer.valueOf(this.currentAccount));
                    }
                }
            }
        } else if (i == v28.v) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                ArrayList arrayList4 = this.M;
                if (!arrayList4.isEmpty()) {
                    ArrayList arrayList5 = (ArrayList) objArr[0];
                    long longValue2 = ((Long) objArr[1]).longValue();
                    ArrayList arrayList6 = null;
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        oq6 oq6Var = (oq6) arrayList4.get(i6);
                        qh7 qh7Var2 = oq6Var.h;
                        if (qh7Var2 != null) {
                            j = qh7.w0(qh7Var2.k);
                        } else {
                            j = 0;
                        }
                        if (longValue2 == j && arrayList5.contains(Integer.valueOf(oq6Var.b))) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(Long.valueOf(oq6Var.a));
                        }
                    }
                    if (arrayList6 != null) {
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            k(((Long) arrayList6.get(i7)).longValue());
                        }
                    }
                }
            }
        } else if (i == v28.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (i(longValue3) && (arrayList = (ArrayList) jv6Var.f(longValue3)) != null) {
                ArrayList arrayList7 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    qh7 qh7Var3 = (qh7) arrayList7.get(i8);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList.size()) {
                            break;
                        } else if (qh7.F1(((TLRPC.Message) arrayList.get(i9)).from_id) == qh7Var3.d1()) {
                            if (!qh7Var3.O3()) {
                                arrayList.remove(i9);
                            } else {
                                arrayList.set(i9, qh7Var3.k);
                            }
                            z2 = true;
                        } else {
                            i9++;
                        }
                    }
                }
                if (z2) {
                    v28.e().k(i3, l2, Integer.valueOf(this.currentAccount));
                }
            }
        }
    }

    public final oq6 h(long j) {
        return (oq6) this.N.f(j);
    }

    public final boolean i(long j) {
        if (this.N.h(j) >= 0) {
            return true;
        }
        return false;
    }

    public final void j(long j) {
        ArrayList arrayList;
        ?? tLMethod_messages_readMessageContents;
        if (!im3.B(j) && (arrayList = (ArrayList) this.c.f(j)) != null && !arrayList.isEmpty()) {
            jv6 jv6Var = this.d;
            Integer num = (Integer) jv6Var.f(j);
            int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
            if (num == null || num.intValue() + 60 <= elapsedRealtime) {
                jv6Var.k(j, Integer.valueOf(elapsedRealtime));
                int i = 0;
                if (im3.y(j)) {
                    long j2 = -j;
                    if (fh2.S(this.currentAccount, j2)) {
                        tLMethod_messages_readMessageContents = new TLMethod_channels_readMessageContents();
                        int size = arrayList.size();
                        while (i < size) {
                            i = jz6.f(((TLRPC.Message) arrayList.get(i)).id, i, 1, tLMethod_messages_readMessageContents.id);
                        }
                        tLMethod_messages_readMessageContents.channel = getMessagesController().j1(j2);
                        getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new hq6(this, (byte) 2));
                    }
                }
                tLMethod_messages_readMessageContents = new TLMethod_messages_readMessageContents();
                int size2 = arrayList.size();
                while (i < size2) {
                    i = jz6.f(((TLRPC.Message) arrayList.get(i)).id, i, 1, tLMethod_messages_readMessageContents.id);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_readMessageContents, new hq6(this, (byte) 2));
            }
        }
    }

    public final void k(long j) {
        Utilities.d.b(new jv(this, j, (byte) 20));
    }

    public final void l(oq6 oq6Var, int i) {
        getMessagesStorage().a.b(new hk4(this, i, oq6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                cn.g3(new vs3((byte) 25));
            }
        }
    }

    public final void n(Location location, boolean z) {
        Location location2;
        if (location == null) {
            return;
        }
        this.I = true;
        if (!z && ((location2 = this.s) == null || location2.distanceTo(location) < 20.0f)) {
            if (this.x) {
                this.w = SystemClock.elapsedRealtime() - 10000;
                this.x = false;
            }
        } else {
            this.w = SystemClock.elapsedRealtime() - 30000;
            this.x = false;
        }
        m(location);
    }

    public final void o(int i, long j, boolean z) {
        oq6 oq6Var = (oq6) this.N.f(j);
        if (oq6Var != null) {
            oq6Var.f = i;
        }
        getMessagesStorage().a.b(new g12(this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new gq6(this, (byte) 6));
        }
    }

    public final void p() {
        LocationManager locationManager = this.e;
        if (!this.H) {
            this.y = SystemClock.elapsedRealtime();
            this.H = true;
            Boolean bool = this.O;
            if (bool == null) {
                ((z63) a.i()).getClass();
                bool = Boolean.valueOf(b.b.hasServices());
                this.O = bool;
            }
            if (bool.booleanValue()) {
                try {
                    ((kc5) this.Q).a.c();
                    return;
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
            }
            try {
                this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
            } catch (Exception e) {
                rk4.g(e, true);
            }
            try {
                this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
            try {
                this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
            } catch (Exception e3) {
                rk4.g(e3, true);
            }
            if (this.s == null) {
                try {
                    m(locationManager.getLastKnownLocation("gps"));
                    if (this.s == null) {
                        m(locationManager.getLastKnownLocation("network"));
                    }
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((z63) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((z63) a.i()).removeLocationUpdates(this.r);
                ((kc5) this.Q).a.d();
            } catch (Throwable th) {
                rk4.g(th, false);
            }
        }
        nq6 nq6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(nq6Var);
        if (z) {
            locationManager.removeUpdates(this.h);
            locationManager.removeUpdates(this.n);
        }
    }

    public final void t() {
        Location location;
        getUserConfig();
        ArrayList arrayList = this.b;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            int i = 0;
            boolean z2 = false;
            while (i < arrayList.size()) {
                oq6 oq6Var = (oq6) arrayList.get(i);
                if (oq6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(oq6Var.a);
                    l(oq6Var, 1);
                    cn.g3(new kq6(this, oq6Var, (byte) 2));
                    i--;
                    z2 = true;
                }
                i++;
            }
            if (z2 && arrayList.isEmpty()) {
                r(true);
            }
        }
        if (this.H) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.I || Math.abs(this.y - elapsedRealtime) > 10000 || (SystemClock.elapsedRealtime() > this.L && Math.abs(this.w - SystemClock.elapsedRealtime()) >= 2000 && (location = this.s) != null && location.getElapsedRealtimeNanos() / 1000000 >= this.y)) {
                this.I = false;
                this.x = true;
                if (SystemClock.elapsedRealtime() - this.w > 2000) {
                    z = true;
                }
                this.y = elapsedRealtime;
                this.w = SystemClock.elapsedRealtime();
                a(z);
            }
        } else if (!arrayList.isEmpty() && Math.abs(this.w - SystemClock.elapsedRealtime()) > 30000) {
            this.y = SystemClock.elapsedRealtime();
            p();
        }
    }
}
