package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class th6 implements Runnable {
    public final byte a = 0;
    public final pi6 b;
    public final qi6 c;
    public final de d;

    public th6(pi6 pi6Var, de deVar, qi6 qi6Var) {
        this.b = pi6Var;
        this.d = deVar;
        this.c = qi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        qi6 qi6Var = this.c;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                deVar.dismiss();
                pi6Var.presentFragment(qi6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(pi6Var.getParentActivity(), kh6.D0().y).getFromLocationName(pi6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = pi6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        qi6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                bm.f3(new th6(pi6Var, deVar, qi6Var));
                return;
        }
    }

    public th6(pi6 pi6Var, qi6 qi6Var, de deVar) {
        this.b = pi6Var;
        this.c = qi6Var;
        this.d = deVar;
    }
}
