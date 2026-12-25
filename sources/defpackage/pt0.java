package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class pt0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final cxc c;
    public final rt0 d;

    public pt0(rt0 rt0Var, LocationManager locationManager, LocationListener[] locationListenerArr, cxc cxcVar) {
        this.d = rt0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = cxcVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(rt0.g(location));
    }
}
