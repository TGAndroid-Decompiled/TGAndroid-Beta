package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class jo6 extends d6 {
    public final vo6 a;

    public jo6(vo6 vo6Var) {
        this.a = vo6Var;
    }

    @Override
    public final void b(int i) {
        vo6 vo6Var = this.a;
        if (i == -1) {
            vo6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = vo6Var.M0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                vo6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } else if (i == 5) {
            vo6Var.K0(false);
        } else if (i == 6) {
            vo6Var.J0(null);
        } else if ((i == 2 || i == 3 || i == 4) && vo6Var.I != null) {
            vo6Var.L0();
            jb5 jb5Var = vo6Var.I;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            jb5Var.j(i2);
        }
    }
}
