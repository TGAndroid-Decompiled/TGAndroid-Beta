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
public final class jp6 extends kh0 implements r18, ru5, su5 {
    public static volatile jp6[] S = new jp6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final cu6 K;
    public long L;
    public final ArrayList M;
    public final cu6 N;
    public Boolean O;
    public boolean P;
    public final vu5 Q;
    public final uu5 R;
    public final cu6 a;
    public final ArrayList b;
    public final cu6 c;
    public final cu6 d;
    public final LocationManager e;
    public final hp6 f;
    public final hp6 h;
    public final hp6 n;
    public final kn4 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public jp6(int i) {
        super(i);
        this.a = new cu6();
        this.b = new ArrayList();
        this.c = new cu6();
        this.d = new cu6();
        this.f = new hp6(this, (byte) 0);
        this.h = new hp6(this, (byte) 0);
        this.n = new hp6(this, (byte) 0);
        this.r = new kn4(this);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new cu6();
        this.M = new ArrayList();
        this.N = new cu6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((re3) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        uu5 onCreateLocationRequest = ((re3) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        fb5 fb5Var = (fb5) onCreateLocationRequest;
        fb5Var.c();
        fb5Var.b();
        fb5Var.a();
        cm.f3(new ap6(this, (byte) 4));
        getMessagesStorage().a.b(new ap6(this, (byte) 0));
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

    public static void d(Location location, int i, wo6 wo6Var) {
        Locale locale;
        Locale locale2;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(wo6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(wo6Var);
        }
        if (location == null) {
            wo6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = on6.D0().y;
        } catch (Exception unused) {
            locale = on6.D0().z;
        }
        Locale locale3 = locale;
        if (locale3.getLanguage().contains("en")) {
            locale2 = locale3;
        } else {
            locale2 = Locale.US;
        }
        iu3 iu3Var = Utilities.e;
        gp6 gp6Var = new gp6(locale3, location, i, locale2, wo6Var);
        iu3Var.c(gp6Var, 300L);
        U.put(wo6Var, gp6Var);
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

    public static jp6 f(int i) {
        jp6 jp6Var;
        jp6 jp6Var2 = S[i];
        if (jp6Var2 == null) {
            synchronized (jp6.class) {
                jp6Var = S[i];
                if (jp6Var == null) {
                    jp6[] jp6VarArr = S;
                    jp6 jp6Var3 = new jp6(i);
                    jp6VarArr[i] = jp6Var3;
                    jp6Var = jp6Var3;
                }
            }
            return jp6Var;
        }
        return jp6Var2;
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
            if (!uhf.d("android.permission.ACCESS_COARSE_LOCATION") && !uhf.d("android.permission.ACCESS_FINE_LOCATION")) {
                LocationSharingService.b();
            } else {
                a.b.startService(new Intent(a.b, LocationSharingService.class));
            }
        } catch (Throwable th) {
            pj4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new a38(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, LocationSharingService.class));
    }

    public final void a(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp6.a(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        int i3 = v18.K4;
        cu6 cu6Var = this.c;
        if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                Long l = (Long) objArr[0];
                long longValue = l.longValue();
                if (i(longValue) && (arrayList2 = (ArrayList) cu6Var.f(longValue)) != null) {
                    ArrayList arrayList3 = (ArrayList) objArr[1];
                    boolean z = false;
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        ug7 ug7Var = (ug7) arrayList3.get(i4);
                        if (ug7Var.H3()) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList2.size()) {
                                    if (ug7.C1(((TLRPC.Message) arrayList2.get(i5)).from_id) == ug7Var.a1()) {
                                        arrayList2.set(i5, ug7Var.k);
                                        break;
                                    }
                                    i5++;
                                } else {
                                    arrayList2.add(ug7Var.k);
                                    break;
                                }
                            }
                            z = true;
                        } else {
                            TLRPC.Message message = ug7Var.k;
                            if (message.action instanceof TLRPC.TL_messageActionGeoProximityReached) {
                                long B0 = ug7.B0(message);
                                if (gl3.D(B0)) {
                                    o(0, B0, false);
                                }
                            }
                        }
                    }
                    if (z) {
                        v18.e().k(i3, l, Integer.valueOf(this.currentAccount));
                    }
                }
            }
        } else if (i == v18.v) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                ArrayList arrayList4 = this.M;
                if (!arrayList4.isEmpty()) {
                    ArrayList arrayList5 = (ArrayList) objArr[0];
                    long longValue2 = ((Long) objArr[1]).longValue();
                    ArrayList arrayList6 = null;
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        ip6 ip6Var = (ip6) arrayList4.get(i6);
                        ug7 ug7Var2 = ip6Var.h;
                        if (ug7Var2 != null) {
                            j = ug7.v0(ug7Var2.k);
                        } else {
                            j = 0;
                        }
                        if (longValue2 == j && arrayList5.contains(Integer.valueOf(ip6Var.b))) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(Long.valueOf(ip6Var.a));
                        }
                    }
                    if (arrayList6 != null) {
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            k(((Long) arrayList6.get(i7)).longValue());
                        }
                    }
                }
            }
        } else if (i == v18.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (i(longValue3) && (arrayList = (ArrayList) cu6Var.f(longValue3)) != null) {
                ArrayList arrayList7 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    ug7 ug7Var3 = (ug7) arrayList7.get(i8);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList.size()) {
                            break;
                        } else if (ug7.C1(((TLRPC.Message) arrayList.get(i9)).from_id) == ug7Var3.a1()) {
                            if (!ug7Var3.H3()) {
                                arrayList.remove(i9);
                            } else {
                                arrayList.set(i9, ug7Var3.k);
                            }
                            z2 = true;
                        } else {
                            i9++;
                        }
                    }
                }
                if (z2) {
                    v18.e().k(i3, l2, Integer.valueOf(this.currentAccount));
                }
            }
        }
    }

    public final ip6 h(long j) {
        return (ip6) this.N.f(j);
    }

    public final boolean i(long j) {
        if (this.N.h(j) >= 0) {
            return true;
        }
        return false;
    }

    public final void j(long j) {
        ArrayList arrayList;
        ?? tL_messages_readMessageContents;
        if (!gl3.B(j) && (arrayList = (ArrayList) this.c.f(j)) != null && !arrayList.isEmpty()) {
            cu6 cu6Var = this.d;
            Integer num = (Integer) cu6Var.f(j);
            int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
            if (num == null || num.intValue() + 60 <= elapsedRealtime) {
                cu6Var.k(j, Integer.valueOf(elapsedRealtime));
                int i = 0;
                if (gl3.y(j)) {
                    long j2 = -j;
                    if (dg2.S(this.currentAccount, j2)) {
                        tL_messages_readMessageContents = new TLRPC.TL_channels_readMessageContents();
                        int size = arrayList.size();
                        while (i < size) {
                            i = ny6.e(((TLRPC.Message) arrayList.get(i)).id, i, 1, tL_messages_readMessageContents.id);
                        }
                        tL_messages_readMessageContents.channel = getMessagesController().h1(j2);
                        getConnectionsManager().sendRequest(tL_messages_readMessageContents, new bp6(this, (byte) 2));
                    }
                }
                tL_messages_readMessageContents = new TLRPC.TL_messages_readMessageContents();
                int size2 = arrayList.size();
                while (i < size2) {
                    i = ny6.e(((TLRPC.Message) arrayList.get(i)).id, i, 1, tL_messages_readMessageContents.id);
                }
                getConnectionsManager().sendRequest(tL_messages_readMessageContents, new bp6(this, (byte) 2));
            }
        }
    }

    public final void k(long j) {
        Utilities.d.b(new ju(this, j, (byte) 20));
    }

    public final void l(ip6 ip6Var, int i) {
        getMessagesStorage().a.b(new fj4(this, i, ip6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                cm.f3(new ur3((byte) 26));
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
        ip6 ip6Var = (ip6) this.N.f(j);
        if (ip6Var != null) {
            ip6Var.f = i;
        }
        getMessagesStorage().a.b(new k02(this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new ap6(this, (byte) 6));
        }
    }

    public final void p() {
        LocationManager locationManager = this.e;
        if (!this.H) {
            this.y = SystemClock.elapsedRealtime();
            this.H = true;
            Boolean bool = this.O;
            if (bool == null) {
                ((re3) a.i()).getClass();
                bool = Boolean.valueOf(b.b.hasServices());
                this.O = bool;
            }
            if (bool.booleanValue()) {
                try {
                    ((trd) ((kn4) this.Q).a).c();
                    return;
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
            try {
                this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
            } catch (Exception e) {
                pj4.g(e, true);
            }
            try {
                this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            try {
                this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
            } catch (Exception e3) {
                pj4.g(e3, true);
            }
            if (this.s == null) {
                try {
                    m(locationManager.getLastKnownLocation("gps"));
                    if (this.s == null) {
                        m(locationManager.getLastKnownLocation("network"));
                    }
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((re3) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((re3) a.i()).removeLocationUpdates(this.r);
                ((trd) ((kn4) this.Q).a).d();
            } catch (Throwable th) {
                pj4.g(th, false);
            }
        }
        hp6 hp6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(hp6Var);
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
                ip6 ip6Var = (ip6) arrayList.get(i);
                if (ip6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(ip6Var.a);
                    l(ip6Var, 1);
                    cm.f3(new ep6(this, ip6Var, (byte) 2));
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
