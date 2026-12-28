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
public final class ek6 extends ph0 implements uv7, aq5, bq5 {
    public static volatile ek6[] S = new ek6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final xo6 K;
    public long L;
    public final ArrayList M;
    public final xo6 N;
    public Boolean O;
    public boolean P;
    public final eq5 Q;
    public final dq5 R;
    public final xo6 a;
    public final ArrayList b;
    public final xo6 c;
    public final xo6 d;
    public final LocationManager e;
    public final ck6 f;
    public final ck6 h;
    public final ck6 n;
    public final yd3 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public ek6(int i) {
        super(i);
        this.a = new xo6();
        this.b = new ArrayList();
        this.c = new xo6();
        this.d = new xo6();
        this.f = new ck6(this, (byte) 0);
        this.h = new ck6(this, (byte) 0);
        this.n = new ck6(this, (byte) 0);
        this.r = new yd3(this, (byte) 24);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new xo6();
        this.M = new ArrayList();
        this.N = new xo6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((bl2) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        dq5 onCreateLocationRequest = ((bl2) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        f85 f85Var = (f85) onCreateLocationRequest;
        f85Var.c();
        f85Var.b();
        f85Var.a();
        nm.h3(new vj6(this, (byte) 4));
        getMessagesStorage().a.b(new vj6(this, (byte) 0));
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

    public static void d(Location location, int i, rj6 rj6Var) {
        Locale locale;
        Locale locale2;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(rj6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(rj6Var);
        }
        if (location == null) {
            rj6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = ki6.D0().y;
        } catch (Exception unused) {
            locale = ki6.D0().z;
        }
        Locale locale3 = locale;
        if (locale3.getLanguage().contains("en")) {
            locale2 = locale3;
        } else {
            locale2 = Locale.US;
        }
        is3 is3Var = Utilities.e;
        bk6 bk6Var = new bk6(locale3, location, i, locale2, rj6Var);
        is3Var.c(bk6Var, 300L);
        U.put(rj6Var, bk6Var);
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

    public static ek6 f(int i) {
        ek6 ek6Var;
        ek6 ek6Var2 = S[i];
        if (ek6Var2 == null) {
            synchronized (ek6.class) {
                ek6Var = S[i];
                if (ek6Var == null) {
                    ek6[] ek6VarArr = S;
                    ek6 ek6Var3 = new ek6(i);
                    ek6VarArr[i] = ek6Var3;
                    ek6Var = ek6Var3;
                }
            }
            return ek6Var;
        }
        return ek6Var2;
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
            if (!nuh.d("android.permission.ACCESS_COARSE_LOCATION") && !nuh.d("android.permission.ACCESS_FINE_LOCATION")) {
                LocationSharingService.b();
            } else {
                a.b.startService(new Intent(a.b, LocationSharingService.class));
            }
        } catch (Throwable th) {
            tg4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new dx7(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, LocationSharingService.class));
    }

    public final void a(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek6.a(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        int i3 = yv7.O4;
        xo6 xo6Var = this.c;
        if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                Long l = (Long) objArr[0];
                long longValue = l.longValue();
                if (i(longValue) && (arrayList2 = (ArrayList) xo6Var.f(longValue)) != null) {
                    ArrayList arrayList3 = (ArrayList) objArr[1];
                    boolean z = false;
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        xa7 xa7Var = (xa7) arrayList3.get(i4);
                        if (xa7Var.P3()) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList2.size()) {
                                    if (xa7.G1(((TLRPC.Message) arrayList2.get(i5)).from_id) == xa7Var.d1()) {
                                        arrayList2.set(i5, xa7Var.k);
                                        break;
                                    }
                                    i5++;
                                } else {
                                    arrayList2.add(xa7Var.k);
                                    break;
                                }
                            }
                            z = true;
                        } else {
                            TLRPC.Message message = xa7Var.k;
                            if (message.action instanceof lcc) {
                                long E0 = xa7.E0(message);
                                if (fj3.D(E0)) {
                                    o(0, E0, false);
                                }
                            }
                        }
                    }
                    if (z) {
                        yv7.e().k(i3, l, Integer.valueOf(this.currentAccount));
                    }
                }
            }
        } else if (i == yv7.v) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                ArrayList arrayList4 = this.M;
                if (!arrayList4.isEmpty()) {
                    ArrayList arrayList5 = (ArrayList) objArr[0];
                    long longValue2 = ((Long) objArr[1]).longValue();
                    ArrayList arrayList6 = null;
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        dk6 dk6Var = (dk6) arrayList4.get(i6);
                        xa7 xa7Var2 = dk6Var.h;
                        if (xa7Var2 != null) {
                            j = xa7.w0(xa7Var2.k);
                        } else {
                            j = 0;
                        }
                        if (longValue2 == j && arrayList5.contains(Integer.valueOf(dk6Var.b))) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(Long.valueOf(dk6Var.a));
                        }
                    }
                    if (arrayList6 != null) {
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            k(((Long) arrayList6.get(i7)).longValue());
                        }
                    }
                }
            }
        } else if (i == yv7.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (i(longValue3) && (arrayList = (ArrayList) xo6Var.f(longValue3)) != null) {
                ArrayList arrayList7 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    xa7 xa7Var3 = (xa7) arrayList7.get(i8);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList.size()) {
                            break;
                        } else if (xa7.G1(((TLRPC.Message) arrayList.get(i9)).from_id) == xa7Var3.d1()) {
                            if (!xa7Var3.P3()) {
                                arrayList.remove(i9);
                            } else {
                                arrayList.set(i9, xa7Var3.k);
                            }
                            z2 = true;
                        } else {
                            i9++;
                        }
                    }
                }
                if (z2) {
                    yv7.e().k(i3, l2, Integer.valueOf(this.currentAccount));
                }
            }
        }
    }

    public final dk6 h(long j) {
        return (dk6) this.N.f(j);
    }

    public final boolean i(long j) {
        if (this.N.h(j) >= 0) {
            return true;
        }
        return false;
    }

    public final void j(long j) {
        ArrayList arrayList;
        ?? i1eVar;
        if (!fj3.B(j) && (arrayList = (ArrayList) this.c.f(j)) != null && !arrayList.isEmpty()) {
            xo6 xo6Var = this.d;
            Integer num = (Integer) xo6Var.f(j);
            int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
            if (num == null || num.intValue() + 60 <= elapsedRealtime) {
                xo6Var.k(j, Integer.valueOf(elapsedRealtime));
                int i = 0;
                if (fj3.y(j)) {
                    long j2 = -j;
                    if (pe2.S(this.currentAccount, j2)) {
                        i1eVar = new frd();
                        int size = arrayList.size();
                        while (i < size) {
                            i = ss6.g(((TLRPC.Message) arrayList.get(i)).id, i, 1, i1eVar.id);
                        }
                        i1eVar.channel = getMessagesController().j1(j2);
                        getConnectionsManager().sendRequest(i1eVar, new wj6(this, (byte) 2));
                    }
                }
                i1eVar = new i1e();
                int size2 = arrayList.size();
                while (i < size2) {
                    i = ss6.g(((TLRPC.Message) arrayList.get(i)).id, i, 1, i1eVar.id);
                }
                getConnectionsManager().sendRequest(i1eVar, new wj6(this, (byte) 2));
            }
        }
    }

    public final void k(long j) {
        Utilities.d.b(new tu(this, j, (byte) 19));
    }

    public final void l(dk6 dk6Var, int i) {
        getMessagesStorage().a.b(new kg4(this, i, dk6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                nm.h3(new wq3((byte) 24));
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
        dk6 dk6Var = (dk6) this.N.f(j);
        if (dk6Var != null) {
            dk6Var.f = i;
        }
        getMessagesStorage().a.b(new gz1(this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new vj6(this, (byte) 6));
        }
    }

    public final void p() {
        LocationManager locationManager = this.e;
        if (!this.H) {
            this.y = SystemClock.elapsedRealtime();
            this.H = true;
            Boolean bool = this.O;
            if (bool == null) {
                ((bl2) a.i()).getClass();
                bool = Boolean.valueOf(b.b.hasServices());
                this.O = bool;
            }
            if (bool.booleanValue()) {
                try {
                    ((w3g) ((bf3) this.Q).b).c();
                    return;
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
            try {
                this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            try {
                this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            try {
                this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
            } catch (Exception e3) {
                tg4.g(e3, true);
            }
            if (this.s == null) {
                try {
                    m(locationManager.getLastKnownLocation("gps"));
                    if (this.s == null) {
                        m(locationManager.getLastKnownLocation("network"));
                    }
                } catch (Exception e4) {
                    tg4.g(e4, true);
                }
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((bl2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((bl2) a.i()).removeLocationUpdates(this.r);
                ((w3g) ((bf3) this.Q).b).d();
            } catch (Throwable th) {
                tg4.g(th, false);
            }
        }
        ck6 ck6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(ck6Var);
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
                dk6 dk6Var = (dk6) arrayList.get(i);
                if (dk6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(dk6Var.a);
                    l(dk6Var, 1);
                    nm.h3(new zj6(this, dk6Var, (byte) 2));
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
