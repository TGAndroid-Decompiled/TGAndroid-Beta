package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class ei6 extends d6 {
    public final qi6 a;

    public ei6(qi6 qi6Var) {
        this.a = qi6Var;
    }

    @Override
    public final void b(int i) {
        qi6 qi6Var = this.a;
        if (i == -1) {
            qi6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = qi6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                qi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                mf4.g(e, true);
            }
        } else if (i == 5) {
            qi6Var.C0(false);
        } else if (i == 6) {
            qi6Var.B0(null);
        } else if ((i == 2 || i == 3 || i == 4) && qi6Var.F != null) {
            qi6Var.D0();
            a65 a65Var = qi6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            a65Var.j(i2);
        }
    }
}
