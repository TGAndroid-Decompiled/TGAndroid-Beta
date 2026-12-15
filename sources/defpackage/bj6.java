package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class bj6 extends d6 {
    public final nj6 a;

    public bj6(nj6 nj6Var) {
        this.a = nj6Var;
    }

    @Override
    public final void b(int i) {
        nj6 nj6Var = this.a;
        if (i == -1) {
            nj6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = nj6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                nj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                bg4.g(e, true);
            }
        } else if (i == 5) {
            nj6Var.D0(false);
        } else if (i == 6) {
            nj6Var.C0(null);
        } else if ((i == 2 || i == 3 || i == 4) && nj6Var.F != null) {
            nj6Var.E0();
            s65 s65Var = nj6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            s65Var.j(i2);
        }
    }
}
