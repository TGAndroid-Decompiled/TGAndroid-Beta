package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class qs0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final yvc c;
    public final ss0 d;

    public qs0(ss0 ss0Var, LocationManager locationManager, LocationListener[] locationListenerArr, yvc yvcVar) {
        this.d = ss0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = yvcVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(ss0.g(location));
    }
}
