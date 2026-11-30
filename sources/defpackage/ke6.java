package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class ke6 implements LocationListener {
    public final byte a;
    public final Object b;

    public ke6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                me6 me6Var = (me6) this.b;
                if (location != null) {
                    Location location2 = me6Var.s;
                    if (location2 != null && (this == me6Var.h || this == me6Var.n)) {
                        if (!me6Var.E && location.distanceTo(location2) > 20.0f) {
                            me6Var.m(location);
                            me6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    me6Var.m(location);
                    return;
                }
                return;
            case 1:
                ep epVar = (ep) this.b;
                if (location != null && ((jz9) epVar.e) != null) {
                    if (g11.a) {
                        yc4.b("found location " + location);
                    }
                    epVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((aaa) epVar.a).T(location);
                        jz9 jz9Var = (jz9) epVar.e;
                        if (jz9Var != null) {
                            gl.r(jz9Var);
                        }
                        epVar.c();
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
