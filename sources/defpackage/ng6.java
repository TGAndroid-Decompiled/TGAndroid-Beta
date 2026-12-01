package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class ng6 implements LocationListener {
    public final byte a;
    public final Object b;

    public ng6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                pg6 pg6Var = (pg6) this.b;
                if (location != null) {
                    Location location2 = pg6Var.s;
                    if (location2 != null && (this == pg6Var.h || this == pg6Var.n)) {
                        if (!pg6Var.E && location.distanceTo(location2) > 20.0f) {
                            pg6Var.m(location);
                            pg6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    pg6Var.m(location);
                    return;
                }
                return;
            case 1:
                dp dpVar = (dp) this.b;
                if (location != null && ((w0a) dpVar.e) != null) {
                    if (r11.a) {
                        ae4.b("found location " + location);
                    }
                    dpVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((jca) dpVar.a).V(location);
                        w0a w0aVar = (w0a) dpVar.e;
                        if (w0aVar != null) {
                            gl.r(w0aVar);
                        }
                        dpVar.c();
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
                    themeActivity.F0(location, false);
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
