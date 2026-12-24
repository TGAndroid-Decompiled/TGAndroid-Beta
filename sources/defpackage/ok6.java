package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class ok6 implements LocationListener {
    public final byte a;
    public final Object b;

    public ok6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                qk6 qk6Var = (qk6) this.b;
                if (location != null) {
                    Location location2 = qk6Var.s;
                    if (location2 != null && (this == qk6Var.h || this == qk6Var.n)) {
                        if (!qk6Var.E && location.distanceTo(location2) > 20.0f) {
                            qk6Var.m(location);
                            qk6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    qk6Var.m(location);
                    return;
                }
                return;
            case 1:
                eq eqVar = (eq) this.b;
                if (location != null && ((jha) eqVar.e) != null) {
                    if (l21.a) {
                        zf4.b("found location " + location);
                    }
                    eqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((lia) eqVar.a).R1(location);
                        jha jhaVar = (jha) eqVar.e;
                        if (jhaVar != null) {
                            bm.r(jhaVar);
                        }
                        eqVar.c();
                        return;
                    }
                    return;
                }
                return;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.P0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.V0);
                    locationManager.removeUpdates(themeActivity.W0);
                    themeActivity.I0(location, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onProviderDisabled(String str) {
        byte b = this.a;
    }

    @Override
    public final void onProviderEnabled(String str) {
        byte b = this.a;
    }

    @Override
    public final void onStatusChanged(String str, int i, Bundle bundle) {
        byte b = this.a;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }

    private final void c(String str) {
    }

    private final void d(String str) {
    }

    private final void e(String str) {
    }

    private final void f(String str) {
    }

    private final void g(String str, int i, Bundle bundle) {
    }

    private final void h(String str, int i, Bundle bundle) {
    }

    private final void i(String str, int i, Bundle bundle) {
    }
}
