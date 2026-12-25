package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ep6 implements Runnable {
    public final byte a = 1;
    public final aq6 b;
    public final bq6 c;
    public final ef d;

    public ep6(aq6 aq6Var, ef efVar, bq6 bq6Var) {
        this.b = aq6Var;
        this.d = efVar;
        this.c = bq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef efVar = this.d;
        bq6 bq6Var = this.c;
        aq6 aq6Var = this.b;
        switch (b) {
            case 0:
                efVar.dismiss();
                aq6Var.presentFragment(bq6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(aq6Var.getParentActivity(), uo6.D0().y).getFromLocationName(aq6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = aq6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        bq6Var.L0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                cn.g3(new ep6(aq6Var, efVar, bq6Var));
                return;
        }
    }

    public ep6(aq6 aq6Var, bq6 bq6Var, ef efVar) {
        this.b = aq6Var;
        this.c = bq6Var;
        this.d = efVar;
    }
}
