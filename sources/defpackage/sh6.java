package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class sh6 implements LocationListener {
    public final byte a;
    public final Object b;

    public sh6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                uh6 uh6Var = (uh6) this.b;
                if (location != null) {
                    Location location2 = uh6Var.s;
                    if (location2 != null && (this == uh6Var.h || this == uh6Var.n)) {
                        if (!uh6Var.E && location.distanceTo(location2) > 20.0f) {
                            uh6Var.m(location);
                            uh6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    uh6Var.m(location);
                    return;
                }
                return;
            case 1:
                rp rpVar = (rp) this.b;
                if (location != null && ((ax9) rpVar.e) != null) {
                    if (e21.a) {
                        ef4.b("found location " + location);
                    }
                    rpVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((gea) rpVar.a).O(location);
                        ax9 ax9Var = (ax9) rpVar.e;
                        if (ax9Var != null) {
                            pl.r(ax9Var);
                        }
                        rpVar.c();
                        return;
                    }
                    return;
                }
                return;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.M0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.S0);
                    locationManager.removeUpdates(themeActivity.T0);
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
