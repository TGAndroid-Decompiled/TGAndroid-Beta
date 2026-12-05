package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class jg6 implements Runnable {
    public final byte a = 1;
    public final fh6 b;
    public final gh6 c;
    public final qd d;

    public jg6(fh6 fh6Var, qd qdVar, gh6 gh6Var) {
        this.b = fh6Var;
        this.d = qdVar;
        this.c = gh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd qdVar = this.d;
        gh6 gh6Var = this.c;
        fh6 fh6Var = this.b;
        switch (b) {
            case 0:
                qdVar.dismiss();
                fh6Var.presentFragment(gh6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(fh6Var.getParentActivity(), ag6.D0().y).getFromLocationName(fh6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = fh6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        gh6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                pl.e3(new jg6(fh6Var, qdVar, gh6Var));
                return;
        }
    }

    public jg6(fh6 fh6Var, gh6 gh6Var, qd qdVar) {
        this.b = fh6Var;
        this.c = gh6Var;
        this.d = qdVar;
    }
}
