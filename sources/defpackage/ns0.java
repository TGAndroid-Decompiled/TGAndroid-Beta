package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class ns0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final ubf c;
    public final ps0 d;

    public ns0(ps0 ps0Var, LocationManager locationManager, LocationListener[] locationListenerArr, ubf ubfVar) {
        this.d = ps0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = ubfVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(ps0.g(location));
    }
}
