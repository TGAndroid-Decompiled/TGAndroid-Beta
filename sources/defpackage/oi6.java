package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class oi6 implements Runnable {
    public final byte a = 0;
    public final kj6 b;
    public final lj6 c;
    public final de d;

    public oi6(kj6 kj6Var, de deVar, lj6 lj6Var) {
        this.b = kj6Var;
        this.d = deVar;
        this.c = lj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        lj6 lj6Var = this.c;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                deVar.dismiss();
                kj6Var.presentFragment(lj6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(kj6Var.getParentActivity(), fi6.D0().y).getFromLocationName(kj6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = kj6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        lj6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                bm.f3(new oi6(kj6Var, deVar, lj6Var));
                return;
        }
    }

    public oi6(kj6 kj6Var, lj6 lj6Var, de deVar) {
        this.b = kj6Var;
        this.c = lj6Var;
        this.d = deVar;
    }
}
