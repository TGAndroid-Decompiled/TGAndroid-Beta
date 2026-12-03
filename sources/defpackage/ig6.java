package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class ig6 extends d6 {
    public final ug6 a;

    public ig6(ug6 ug6Var) {
        this.a = ug6Var;
    }

    @Override
    public final void b(int i) {
        ug6 ug6Var = this.a;
        if (i == -1) {
            ug6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = ug6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                ug6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                ue4.g(e, true);
            }
        } else if (i == 5) {
            ug6Var.C0(false);
        } else if (i == 6) {
            ug6Var.B0(null);
        } else if ((i == 2 || i == 3 || i == 4) && ug6Var.F != null) {
            ug6Var.D0();
            g45 g45Var = ug6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            g45Var.j(i2);
        }
    }
}
