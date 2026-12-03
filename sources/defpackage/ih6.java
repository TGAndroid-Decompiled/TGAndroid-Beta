package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class ih6 implements LocationListener {
    public final byte a;
    public final Object b;

    public ih6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                kh6 kh6Var = (kh6) this.b;
                if (location != null) {
                    Location location2 = kh6Var.s;
                    if (location2 != null && (this == kh6Var.h || this == kh6Var.n)) {
                        if (!kh6Var.E && location.distanceTo(location2) > 20.0f) {
                            kh6Var.m(location);
                            kh6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    kh6Var.m(location);
                    return;
                }
                return;
            case 1:
                rp rpVar = (rp) this.b;
                if (location != null && ((d1a) rpVar.e) != null) {
                    if (e21.a) {
                        ve4.b("found location " + location);
                    }
                    rpVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((zca) rpVar.a).N(location);
                        d1a d1aVar = (d1a) rpVar.e;
                        if (d1aVar != null) {
                            pl.r(d1aVar);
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
