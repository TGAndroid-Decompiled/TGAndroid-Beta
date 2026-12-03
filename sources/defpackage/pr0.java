package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class pr0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final qic c;
    public final rr0 d;

    public pr0(rr0 rr0Var, LocationManager locationManager, LocationListener[] locationListenerArr, qic qicVar) {
        this.d = rr0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = qicVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(rr0.g(location));
    }
}
