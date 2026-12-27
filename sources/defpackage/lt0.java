package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class lt0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final qhe c;
    public final nt0 d;

    public lt0(nt0 nt0Var, LocationManager locationManager, LocationListener[] locationListenerArr, qhe qheVar) {
        this.d = nt0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = qheVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(nt0.g(location));
    }
}
