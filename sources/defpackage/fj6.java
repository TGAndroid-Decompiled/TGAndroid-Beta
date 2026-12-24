package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class fj6 implements Runnable {
    public final byte a = 1;
    public final bk6 b;
    public final ck6 c;
    public final de d;

    public fj6(bk6 bk6Var, de deVar, ck6 ck6Var) {
        this.b = bk6Var;
        this.d = deVar;
        this.c = ck6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        ck6 ck6Var = this.c;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                deVar.dismiss();
                bk6Var.presentFragment(ck6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(bk6Var.getParentActivity(), wi6.D0().y).getFromLocationName(bk6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = bk6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        ck6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                bm.g3(new fj6(bk6Var, deVar, ck6Var));
                return;
        }
    }

    public fj6(bk6 bk6Var, ck6 ck6Var, de deVar) {
        this.b = bk6Var;
        this.c = ck6Var;
        this.d = deVar;
    }
}
