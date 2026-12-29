package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLObject;
public final class pj6 implements Runnable {
    public final byte a = 1;
    public final kk6 b;
    public final lk6 c;
    public final ze d;

    public pj6(kk6 kk6Var, ze zeVar, lk6 lk6Var) {
        this.b = kk6Var;
        this.d = zeVar;
        this.c = lk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze zeVar = this.d;
        lk6 lk6Var = this.c;
        kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                zeVar.dismiss();
                kk6Var.presentFragment(lk6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(kk6Var.getParentActivity(), fj6.D0().y).getFromLocationName(kk6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        ?? tLObject = new TLObject();
                        tLObject.address = kk6Var.y;
                        ?? tLObject2 = new TLObject();
                        tLObject.geo_point = tLObject2;
                        tLObject2.lat = address.getLatitude();
                        tLObject.geo_point._long = address.getLongitude();
                        lk6Var.L0 = tLObject;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                nm.h3(new pj6(kk6Var, zeVar, lk6Var));
                return;
        }
    }

    public pj6(kk6 kk6Var, lk6 lk6Var, ze zeVar) {
        this.b = kk6Var;
        this.c = lk6Var;
        this.d = zeVar;
    }
}
