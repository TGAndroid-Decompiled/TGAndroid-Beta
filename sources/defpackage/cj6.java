package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class cj6 extends d6 {
    public final oj6 a;

    public cj6(oj6 oj6Var) {
        this.a = oj6Var;
    }

    @Override
    public final void b(int i) {
        oj6 oj6Var = this.a;
        if (i == -1) {
            oj6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = oj6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                oj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } else if (i == 5) {
            oj6Var.D0(false);
        } else if (i == 6) {
            oj6Var.C0(null);
        } else if ((i == 2 || i == 3 || i == 4) && oj6Var.F != null) {
            oj6Var.E0();
            t65 t65Var = oj6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            t65Var.j(i2);
        }
    }
}
