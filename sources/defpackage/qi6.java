package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class qi6 implements Runnable {
    public final byte a = 0;
    public final mj6 b;
    public final nj6 c;
    public final de d;

    public qi6(mj6 mj6Var, de deVar, nj6 nj6Var) {
        this.b = mj6Var;
        this.d = deVar;
        this.c = nj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        nj6 nj6Var = this.c;
        mj6 mj6Var = this.b;
        switch (b) {
            case 0:
                deVar.dismiss();
                mj6Var.presentFragment(nj6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(mj6Var.getParentActivity(), hi6.D0().y).getFromLocationName(mj6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = mj6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        nj6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                bm.f3(new qi6(mj6Var, deVar, nj6Var));
                return;
        }
    }

    public qi6(mj6 mj6Var, nj6 nj6Var, de deVar) {
        this.b = mj6Var;
        this.c = nj6Var;
        this.d = deVar;
    }
}
