package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ap6 implements Runnable {
    public final byte a = 0;
    public final wp6 b;
    public final xp6 c;
    public final df d;

    public ap6(wp6 wp6Var, df dfVar, xp6 xp6Var) {
        this.b = wp6Var;
        this.d = dfVar;
        this.c = xp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df dfVar = this.d;
        xp6 xp6Var = this.c;
        wp6 wp6Var = this.b;
        switch (b) {
            case 0:
                dfVar.dismiss();
                wp6Var.presentFragment(xp6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(wp6Var.getParentActivity(), qo6.D0().y).getFromLocationName(wp6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        ?? tLObject = new TLObject();
                        tLObject.address = wp6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tLObject.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tLObject.geo_point._long = address.getLongitude();
                        xp6Var.L0 = tLObject;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                an.h3(new ap6(wp6Var, dfVar, xp6Var));
                return;
        }
    }

    public ap6(wp6 wp6Var, xp6 xp6Var, df dfVar) {
        this.b = wp6Var;
        this.c = xp6Var;
        this.d = dfVar;
    }
}
