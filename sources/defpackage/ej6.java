package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class ej6 extends d6 {
    public final qj6 a;

    public ej6(qj6 qj6Var) {
        this.a = qj6Var;
    }

    @Override
    public final void b(int i) {
        qj6 qj6Var = this.a;
        if (i == -1) {
            qj6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = qj6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                qj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } else if (i == 5) {
            qj6Var.D0(false);
        } else if (i == 6) {
            qj6Var.C0(null);
        } else if ((i == 2 || i == 3 || i == 4) && qj6Var.F != null) {
            qj6Var.E0();
            v65 v65Var = qj6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            v65Var.j(i2);
        }
    }
}
