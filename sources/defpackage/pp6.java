package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class pp6 extends d6 {
    public final bq6 a;

    public pp6(bq6 bq6Var) {
        this.a = bq6Var;
    }

    @Override
    public final void b(int i) {
        bq6 bq6Var = this.a;
        if (i == -1) {
            bq6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = bq6Var.M0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                bq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } else if (i == 5) {
            bq6Var.K0(false);
        } else if (i == 6) {
            bq6Var.J0(null);
        } else if ((i == 2 || i == 3 || i == 4) && bq6Var.I != null) {
            bq6Var.L0();
            pc5 pc5Var = bq6Var.I;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            pc5Var.j(i2);
        }
    }
}
