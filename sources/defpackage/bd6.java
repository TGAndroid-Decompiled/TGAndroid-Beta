package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class bd6 implements Runnable {
    public final byte a = 0;
    public final xd6 b;
    public final yd6 c;
    public final hd d;

    public bd6(xd6 xd6Var, hd hdVar, yd6 yd6Var) {
        this.b = xd6Var;
        this.d = hdVar;
        this.c = yd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd hdVar = this.d;
        yd6 yd6Var = this.c;
        xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                hdVar.dismiss();
                xd6Var.presentFragment(yd6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(xd6Var.getParentActivity(), sc6.D0().y).getFromLocationName(xd6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = xd6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        yd6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                gl.d3(new bd6(xd6Var, hdVar, yd6Var));
                return;
        }
    }

    public bd6(xd6 xd6Var, yd6 yd6Var, hd hdVar) {
        this.b = xd6Var;
        this.c = yd6Var;
        this.d = hdVar;
    }
}
