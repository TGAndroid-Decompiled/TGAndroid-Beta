package defpackage;

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLObject;
public final class ui6 implements Runnable {
    public final byte a = 1;
    public final pj6 b;
    public final qj6 c;
    public final ze d;

    public ui6(pj6 pj6Var, ze zeVar, qj6 qj6Var) {
        this.b = pj6Var;
        this.d = zeVar;
        this.c = qj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze zeVar = this.d;
        qj6 qj6Var = this.c;
        pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                zeVar.dismiss();
                pj6Var.presentFragment(qj6Var);
                return;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(pj6Var.getParentActivity(), ki6.D0().y).getFromLocationName(pj6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        ?? tLObject = new TLObject();
                        tLObject.address = pj6Var.y;
                        ?? tLObject2 = new TLObject();
                        tLObject.geo_point = tLObject2;
                        tLObject2.lat = address.getLatitude();
                        tLObject.geo_point._long = address.getLongitude();
                        qj6Var.L0 = tLObject;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                nm.h3(new ui6(pj6Var, zeVar, qj6Var));
                return;
        }
    }

    public ui6(pj6 pj6Var, qj6 qj6Var, ze zeVar) {
        this.b = pj6Var;
        this.c = qj6Var;
        this.d = zeVar;
    }
}
