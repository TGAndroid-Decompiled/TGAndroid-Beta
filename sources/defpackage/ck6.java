package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class ck6 implements LocationListener {
    public final byte a;
    public final Object b;

    public ck6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                ek6 ek6Var = (ek6) this.b;
                if (location != null) {
                    Location location2 = ek6Var.s;
                    if (location2 != null && (this == ek6Var.h || this == ek6Var.n)) {
                        if (!ek6Var.H && location.distanceTo(location2) > 20.0f) {
                            ek6Var.m(location);
                            ek6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    ek6Var.m(location);
                    return;
                }
                return;
            case 1:
                qq qqVar = (qq) this.b;
                if (location != null && ((i7a) qqVar.e) != null) {
                    if (y21.a) {
                        tg4.b("found location " + location);
                    }
                    qqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((rfa) qqVar.a).Q(location);
                        i7a i7aVar = (i7a) qqVar.e;
                        if (i7aVar != null) {
                            nm.r(i7aVar);
                        }
                        qqVar.c();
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
