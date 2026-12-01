package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class df6 implements Runnable {
    public final byte a = 1;
    public final zf6 b;
    public final ag6 c;
    public final hd d;

    public df6(zf6 zf6Var, hd hdVar, ag6 ag6Var) {
        this.b = zf6Var;
        this.d = hdVar;
        this.c = ag6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd hdVar = this.d;
        ag6 ag6Var = this.c;
        zf6 zf6Var = this.b;
        switch (b) {
            case 0:
                hdVar.dismiss();
                zf6Var.presentFragment(ag6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(zf6Var.getParentActivity(), ue6.D0().y).getFromLocationName(zf6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = zf6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        ag6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                gl.d3(new df6(zf6Var, hdVar, ag6Var));
                return;
        }
    }

    public df6(zf6 zf6Var, ag6 ag6Var, hd hdVar) {
        this.b = zf6Var;
        this.c = ag6Var;
        this.d = hdVar;
    }
}
