package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ti6 implements Runnable {
    public final byte a = 0;
    public final pj6 b;
    public final qj6 c;
    public final de d;

    public ti6(pj6 pj6Var, de deVar, qj6 qj6Var) {
        this.b = pj6Var;
        this.d = deVar;
        this.c = qj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        qj6 qj6Var = this.c;
        pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                deVar.dismiss();
                pj6Var.presentFragment(qj6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(pj6Var.getParentActivity(), ki6.D0().y).getFromLocationName(pj6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = pj6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        qj6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                bm.f3(new ti6(pj6Var, deVar, qj6Var));
                return;
        }
    }

    public ti6(pj6 pj6Var, qj6 qj6Var, de deVar) {
        this.b = pj6Var;
        this.c = qj6Var;
        this.d = deVar;
    }
}
