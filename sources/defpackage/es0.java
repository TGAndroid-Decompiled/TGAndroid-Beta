package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class es0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final yjf c;
    public final gs0 d;

    public es0(gs0 gs0Var, LocationManager locationManager, LocationListener[] locationListenerArr, yjf yjfVar) {
        this.d = gs0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = yjfVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(gs0.g(location));
    }
}
