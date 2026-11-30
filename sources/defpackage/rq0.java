package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class rq0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final ngc c;
    public final tq0 d;

    public rq0(tq0 tq0Var, LocationManager locationManager, LocationListener[] locationListenerArr, ngc ngcVar) {
        this.d = tq0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = ngcVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(tq0.g(location));
    }
}
