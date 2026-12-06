package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class ur0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final mkc c;
    public final wr0 d;

    public ur0(wr0 wr0Var, LocationManager locationManager, LocationListener[] locationListenerArr, mkc mkcVar) {
        this.d = wr0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = mkcVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(wr0.g(location));
    }
}
