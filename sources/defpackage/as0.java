package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class as0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final qmc c;
    public final cs0 d;

    public as0(cs0 cs0Var, LocationManager locationManager, LocationListener[] locationListenerArr, qmc qmcVar) {
        this.d = cs0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = qmcVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(cs0.g(location));
    }
}
