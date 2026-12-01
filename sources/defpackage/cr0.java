package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class cr0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final vhc c;
    public final er0 d;

    public cr0(er0 er0Var, LocationManager locationManager, LocationListener[] locationListenerArr, vhc vhcVar) {
        this.d = er0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = vhcVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(er0.g(location));
    }
}
