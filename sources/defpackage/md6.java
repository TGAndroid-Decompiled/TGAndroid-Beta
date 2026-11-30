package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class md6 extends d6 {
    public final yd6 a;

    public md6(yd6 yd6Var) {
        this.a = yd6Var;
    }

    @Override
    public final void b(int i) {
        yd6 yd6Var = this.a;
        if (i == -1) {
            yd6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = yd6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                yd6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                yc4.g(e, true);
            }
        } else if (i == 5) {
            yd6Var.B0(false);
        } else if (i == 6) {
            yd6Var.A0(null);
        } else if ((i == 2 || i == 3 || i == 4) && yd6Var.F != null) {
            yd6Var.C0();
            u15 u15Var = yd6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            u15Var.j(i2);
        }
    }
}
