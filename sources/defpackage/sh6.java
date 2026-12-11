package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class sh6 implements Runnable {
    public final byte a = 0;
    public final oi6 b;
    public final pi6 c;
    public final ce d;

    public sh6(oi6 oi6Var, ce ceVar, pi6 pi6Var) {
        this.b = oi6Var;
        this.d = ceVar;
        this.c = pi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce ceVar = this.d;
        pi6 pi6Var = this.c;
        oi6 oi6Var = this.b;
        switch (b) {
            case 0:
                ceVar.dismiss();
                oi6Var.presentFragment(pi6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(oi6Var.getParentActivity(), jh6.D0().y).getFromLocationName(oi6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = oi6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        pi6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                am.f3(new sh6(oi6Var, ceVar, pi6Var));
                return;
        }
    }

    public sh6(oi6 oi6Var, pi6 pi6Var, ce ceVar) {
        this.b = oi6Var;
        this.c = pi6Var;
        this.d = ceVar;
    }
}
