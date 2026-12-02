package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class or0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final qic c;
    public final qr0 d;

    public or0(qr0 qr0Var, LocationManager locationManager, LocationListener[] locationListenerArr, qic qicVar) {
        this.d = qr0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = qicVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(qr0.g(location));
    }
}
