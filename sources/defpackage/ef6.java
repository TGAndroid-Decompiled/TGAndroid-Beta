package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ef6 implements Runnable {
    public final byte a = 1;
    public final ag6 b;
    public final bg6 c;
    public final hd d;

    public ef6(ag6 ag6Var, hd hdVar, bg6 bg6Var) {
        this.b = ag6Var;
        this.d = hdVar;
        this.c = bg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd hdVar = this.d;
        bg6 bg6Var = this.c;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                hdVar.dismiss();
                ag6Var.presentFragment(bg6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(ag6Var.getParentActivity(), ve6.D0().y).getFromLocationName(ag6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = ag6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        bg6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                gl.d3(new ef6(ag6Var, hdVar, bg6Var));
                return;
        }
    }

    public ef6(ag6 ag6Var, bg6 bg6Var, hd hdVar) {
        this.b = ag6Var;
        this.c = bg6Var;
        this.d = hdVar;
    }
}
