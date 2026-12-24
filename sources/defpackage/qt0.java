package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class qt0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final kyc c;
    public final st0 d;

    public qt0(st0 st0Var, LocationManager locationManager, LocationListener[] locationListenerArr, kyc kycVar) {
        this.d = st0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = kycVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(st0.g(location));
    }
}
