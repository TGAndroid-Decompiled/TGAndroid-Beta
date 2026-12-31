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
public final class ih6 extends jh0 implements ss7, wm5, xm5 {
    public static volatile ih6[] S = new ih6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final bm6 K;
    public long L;
    public final ArrayList M;
    public final bm6 N;
    public Boolean O;
    public boolean P;
    public final an5 Q;
    public final zm5 R;
    public final bm6 a;
    public final ArrayList b;
    public final bm6 c;
    public final bm6 d;
    public final LocationManager e;
    public final gh6 f;
    public final gh6 h;
    public final gh6 n;
    public final lh3 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public ih6(int i) {
        super(i);
        this.a = new bm6();
        this.b = new ArrayList();
        this.c = new bm6();
        this.d = new bm6();
        this.f = new gh6(this, (byte) 0);
        this.h = new gh6(this, (byte) 0);
        this.n = new gh6(this, (byte) 0);
        this.r = new lh3(this, (byte) 19);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new bm6();
        this.M = new ArrayList();
        this.N = new bm6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((oh2) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        zm5 onCreateLocationRequest = ((oh2) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        l55 l55Var = (l55) onCreateLocationRequest;
        l55Var.c();
        l55Var.b();
        l55Var.a();
        pm.h3(new ah6(this, (byte) 4));
        getMessagesStorage().a.b(new ah6(this, (byte) 0));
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

    public static void d(Location location, int i, wg6 wg6Var) {
        Locale locale;
        Locale locale2;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(wg6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(wg6Var);
        }
        if (location == null) {
            wg6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = rf6.D0().y;
        } catch (Exception unused) {
            locale = rf6.D0().z;
        }
        Locale locale3 = locale;
        if (locale3.getLanguage().contains("en")) {
            locale2 = locale3;
        } else {
            locale2 = Locale.US;
        }
        tq3 tq3Var = Utilities.e;
        fh6 fh6Var = new fh6(locale3, location, i, locale2, wg6Var);
        tq3Var.c(fh6Var, 300L);
        U.put(wg6Var, fh6Var);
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

    public static ih6 f(int i) {
        ih6 ih6Var;
        ih6 ih6Var2 = S[i];
        if (ih6Var2 == null) {
            synchronized (ih6.class) {
                ih6Var = S[i];
                if (ih6Var == null) {
                    ih6[] ih6VarArr = S;
                    ih6 ih6Var3 = new ih6(i);
                    ih6VarArr[i] = ih6Var3;
                    ih6Var = ih6Var3;
                }
            }
            return ih6Var;
        }
        return ih6Var2;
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
            if (!l6i.d("android.permission.ACCESS_COARSE_LOCATION") && !l6i.d("android.permission.ACCESS_FINE_LOCATION")) {
                LocationSharingService.b();
            } else {
                a.b.startService(new Intent(a.b, LocationSharingService.class));
            }
        } catch (Throwable th) {
            qe4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new bu7(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, LocationSharingService.class));
    }

    public final void a(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih6.a(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        int i3 = ws7.O4;
        bm6 bm6Var = this.c;
        if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                Long l = (Long) objArr[0];
                long longValue = l.longValue();
                if (i(longValue) && (arrayList2 = (ArrayList) bm6Var.f(longValue)) != null) {
                    ArrayList arrayList3 = (ArrayList) objArr[1];
                    boolean z = false;
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        z77 z77Var = (z77) arrayList3.get(i4);
                        if (z77Var.Q3()) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList2.size()) {
                                    if (z77.G1(((fac) arrayList2.get(i5)).from_id) == z77Var.d1()) {
                                        arrayList2.set(i5, z77Var.k);
                                        break;
                                    }
                                    i5++;
                                } else {
                                    arrayList2.add(z77Var.k);
                                    break;
                                }
                            }
                            z = true;
                        } else {
                            fac facVar = z77Var.k;
                            if (facVar.action instanceof lbc) {
                                long E0 = z77.E0(facVar);
                                if (nth.D(E0)) {
                                    o(0, E0, false);
                                }
                            }
                        }
                    }
                    if (z) {
                        ws7.e().k(i3, l, Integer.valueOf(this.currentAccount));
                    }
                }
            }
        } else if (i == ws7.v) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                ArrayList arrayList4 = this.M;
                if (!arrayList4.isEmpty()) {
                    ArrayList arrayList5 = (ArrayList) objArr[0];
                    long longValue2 = ((Long) objArr[1]).longValue();
                    ArrayList arrayList6 = null;
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        hh6 hh6Var = (hh6) arrayList4.get(i6);
                        z77 z77Var2 = hh6Var.h;
                        if (z77Var2 != null) {
                            j = z77.w0(z77Var2.k);
                        } else {
                            j = 0;
                        }
                        if (longValue2 == j && arrayList5.contains(Integer.valueOf(hh6Var.b))) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(Long.valueOf(hh6Var.a));
                        }
                    }
                    if (arrayList6 != null) {
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            k(((Long) arrayList6.get(i7)).longValue());
                        }
                    }
                }
            }
        } else if (i == ws7.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (i(longValue3) && (arrayList = (ArrayList) bm6Var.f(longValue3)) != null) {
                ArrayList arrayList7 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    z77 z77Var3 = (z77) arrayList7.get(i8);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList.size()) {
                            break;
                        } else if (z77.G1(((fac) arrayList.get(i9)).from_id) == z77Var3.d1()) {
                            if (!z77Var3.Q3()) {
                                arrayList.remove(i9);
                            } else {
                                arrayList.set(i9, z77Var3.k);
                            }
                            z2 = true;
                        } else {
                            i9++;
                        }
                    }
                }
                if (z2) {
                    ws7.e().k(i3, l2, Integer.valueOf(this.currentAccount));
                }
            }
        }
    }

    public final hh6 h(long j) {
        return (hh6) this.N.f(j);
    }

    public final boolean i(long j) {
        if (this.N.h(j) >= 0) {
            return true;
        }
        return false;
    }

    public final void j(long j) {
        ArrayList arrayList;
        ?? gdeVar;
        if (!nth.B(j) && (arrayList = (ArrayList) this.c.f(j)) != null && !arrayList.isEmpty()) {
            bm6 bm6Var = this.d;
            Integer num = (Integer) bm6Var.f(j);
            int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
            if (num == null || num.intValue() + 60 <= elapsedRealtime) {
                bm6Var.k(j, Integer.valueOf(elapsedRealtime));
                int i = 0;
                if (nth.y(j)) {
                    long j2 = -j;
                    if (gd2.S(this.currentAccount, j2)) {
                        gdeVar = new c3e();
                        int size = arrayList.size();
                        while (i < size) {
                            i = zo6.h(((fac) arrayList.get(i)).id, i, 1, gdeVar.id);
                        }
                        gdeVar.channel = getMessagesController().j1(j2);
                        getConnectionsManager().sendRequest(gdeVar, new bh6(this, (byte) 2));
                    }
                }
                gdeVar = new gde();
                int size2 = arrayList.size();
                while (i < size2) {
                    i = zo6.h(((fac) arrayList.get(i)).id, i, 1, gdeVar.id);
                }
                getConnectionsManager().sendRequest(gdeVar, new bh6(this, (byte) 2));
            }
        }
    }

    public final void k(long j) {
        Utilities.d.b(new uu(this, j, (byte) 19));
    }

    public final void l(hh6 hh6Var, int i) {
        getMessagesStorage().a.b(new he4(this, i, hh6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                pm.h3(new hp3((byte) 28));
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
        hh6 hh6Var = (hh6) this.N.f(j);
        if (hh6Var != null) {
            hh6Var.f = i;
        }
        getMessagesStorage().a.b(new gy1(this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new ah6(this, (byte) 6));
        }
    }

    public final void p() {
        LocationManager locationManager = this.e;
        if (!this.H) {
            this.y = SystemClock.elapsedRealtime();
            this.H = true;
            Boolean bool = this.O;
            if (bool == null) {
                ((oh2) a.i()).getClass();
                bool = Boolean.valueOf(b.b.hasServices());
                this.O = bool;
            }
            if (bool.booleanValue()) {
                try {
                    ((gfg) ((lh3) this.Q).b).c();
                    return;
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            try {
                this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            try {
                this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            try {
                this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
            if (this.s == null) {
                try {
                    m(locationManager.getLastKnownLocation("gps"));
                    if (this.s == null) {
                        m(locationManager.getLastKnownLocation("network"));
                    }
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((oh2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((oh2) a.i()).removeLocationUpdates(this.r);
                ((gfg) ((lh3) this.Q).b).d();
            } catch (Throwable th) {
                qe4.g(th, false);
            }
        }
        gh6 gh6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(gh6Var);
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
                hh6 hh6Var = (hh6) arrayList.get(i);
                if (hh6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(hh6Var.a);
                    l(hh6Var, 1);
                    pm.h3(new dh6(this, hh6Var, (byte) 2));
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
