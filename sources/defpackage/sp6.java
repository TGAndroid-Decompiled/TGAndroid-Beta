package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class sp6 extends d6 {
    public final eq6 a;

    public sp6(eq6 eq6Var) {
        this.a = eq6Var;
    }

    @Override
    public final void b(int i) {
        eq6 eq6Var = this.a;
        if (i == -1) {
            eq6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = eq6Var.M0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                eq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } else if (i == 5) {
            eq6Var.K0(false);
        } else if (i == 6) {
            eq6Var.J0(null);
        } else if ((i == 2 || i == 3 || i == 4) && eq6Var.I != null) {
            eq6Var.L0();
            sc5 sc5Var = eq6Var.I;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            sc5Var.j(i2);
        }
    }
}
