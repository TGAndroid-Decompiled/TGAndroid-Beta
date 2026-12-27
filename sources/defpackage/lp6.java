package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class lp6 extends d6 {
    public final xp6 a;

    public lp6(xp6 xp6Var) {
        this.a = xp6Var;
    }

    @Override
    public final void b(int i) {
        xp6 xp6Var = this.a;
        if (i == -1) {
            xp6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = xp6Var.M0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                xp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } else if (i == 5) {
            xp6Var.K0(false);
        } else if (i == 6) {
            xp6Var.J0(null);
        } else if ((i == 2 || i == 3 || i == 4) && xp6Var.I != null) {
            xp6Var.L0();
            mc5 mc5Var = xp6Var.I;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            mc5Var.j(i2);
        }
    }
}
