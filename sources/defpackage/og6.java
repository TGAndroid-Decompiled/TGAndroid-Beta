package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class og6 implements Runnable {
    public final byte a = 1;
    public final kh6 b;
    public final lh6 c;
    public final wd d;

    public og6(kh6 kh6Var, wd wdVar, lh6 lh6Var) {
        this.b = kh6Var;
        this.d = wdVar;
        this.c = lh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd wdVar = this.d;
        lh6 lh6Var = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                wdVar.dismiss();
                kh6Var.presentFragment(lh6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(kh6Var.getParentActivity(), fg6.D0().y).getFromLocationName(kh6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = kh6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        lh6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
                ul.e3(new og6(kh6Var, wdVar, lh6Var));
                return;
        }
    }

    public og6(kh6 kh6Var, lh6 lh6Var, wd wdVar) {
        this.b = kh6Var;
        this.c = lh6Var;
        this.d = wdVar;
    }
}
