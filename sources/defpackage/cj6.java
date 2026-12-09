package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class cj6 implements LocationListener {
    public final byte a;
    public final Object b;

    public cj6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                ej6 ej6Var = (ej6) this.b;
                if (location != null) {
                    Location location2 = ej6Var.s;
                    if (location2 != null && (this == ej6Var.h || this == ej6Var.n)) {
                        if (!ej6Var.E && location.distanceTo(location2) > 20.0f) {
                            ej6Var.m(location);
                            ej6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    ej6Var.m(location);
                    return;
                }
                return;
            case 1:
                dq dqVar = (dq) this.b;
                if (location != null && ((jea) dqVar.e) != null) {
                    if (o21.a) {
                        mf4.b("found location " + location);
                    }
                    dqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((mfa) dqVar.a).S(location);
                        jea jeaVar = (jea) dqVar.e;
                        if (jeaVar != null) {
                            bm.r(jeaVar);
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
                    themeActivity.G0(location, false);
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
