package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class qj6 extends d6 {
    public final ck6 a;

    public qj6(ck6 ck6Var) {
        this.a = ck6Var;
    }

    @Override
    public final void b(int i) {
        ck6 ck6Var = this.a;
        if (i == -1) {
            ck6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = ck6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                ck6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else if (i == 5) {
            ck6Var.D0(false);
        } else if (i == 6) {
            ck6Var.C0(null);
        } else if ((i == 2 || i == 3 || i == 4) && ck6Var.F != null) {
            ck6Var.E0();
            d75 d75Var = ck6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            d75Var.j(i2);
        }
    }
}
