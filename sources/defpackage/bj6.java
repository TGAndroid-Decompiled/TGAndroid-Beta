package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class bj6 implements LocationListener {
    public final byte a;
    public final Object b;

    public bj6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                dj6 dj6Var = (dj6) this.b;
                if (location != null) {
                    Location location2 = dj6Var.s;
                    if (location2 != null && (this == dj6Var.h || this == dj6Var.n)) {
                        if (!dj6Var.E && location.distanceTo(location2) > 20.0f) {
                            dj6Var.m(location);
                            dj6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    dj6Var.m(location);
                    return;
                }
                return;
            case 1:
                dq dqVar = (dq) this.b;
                if (location != null && ((mw9) dqVar.e) != null) {
                    if (o21.a) {
                        lf4.b("found location " + location);
                    }
                    dqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((efa) dqVar.a).K(location);
                        mw9 mw9Var = (mw9) dqVar.e;
                        if (mw9Var != null) {
                            am.r(mw9Var);
                        }
                        dqVar.c();
                        return;
                    }
                    return;
                }
                return;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.L0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.R0);
                    locationManager.removeUpdates(themeActivity.S0);
                    themeActivity.H0(location, false);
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
