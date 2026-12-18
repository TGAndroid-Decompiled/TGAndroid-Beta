package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class hp6 implements LocationListener {
    public final byte a;
    public final Object b;

    public hp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                jp6 jp6Var = (jp6) this.b;
                if (location != null) {
                    Location location2 = jp6Var.s;
                    if (location2 != null && (this == jp6Var.h || this == jp6Var.n)) {
                        if (!jp6Var.H && location.distanceTo(location2) > 20.0f) {
                            jp6Var.m(location);
                            jp6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    jp6Var.m(location);
                    return;
                }
                return;
            case 1:
                fq fqVar = (fq) this.b;
                if (location != null && ((cla) fqVar.e) != null) {
                    if (g31.a) {
                        pj4.b("found location " + location);
                    }
                    fqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((joa) fqVar.a).K0(location);
                        cla claVar = (cla) fqVar.e;
                        if (claVar != null) {
                            cm.r(claVar);
                        }
                        fqVar.c();
                        return;
                    }
                    return;
                }
                return;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.S0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.Y0);
                    locationManager.removeUpdates(themeActivity.Z0);
                    themeActivity.P0(location, false);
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
