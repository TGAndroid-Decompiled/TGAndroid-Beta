package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class di6 extends d6 {
    public final pi6 a;

    public di6(pi6 pi6Var) {
        this.a = pi6Var;
    }

    @Override
    public final void b(int i) {
        pi6 pi6Var = this.a;
        if (i == -1) {
            pi6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = pi6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                pi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                lf4.g(e, true);
            }
        } else if (i == 5) {
            pi6Var.D0(false);
        } else if (i == 6) {
            pi6Var.C0(null);
        } else if ((i == 2 || i == 3 || i == 4) && pi6Var.F != null) {
            pi6Var.E0();
            a65 a65Var = pi6Var.F;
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
