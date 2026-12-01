package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class of6 extends d6 {
    public final ag6 a;

    public of6(ag6 ag6Var) {
        this.a = ag6Var;
    }

    @Override
    public final void b(int i) {
        ag6 ag6Var = this.a;
        if (i == -1) {
            ag6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = ag6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                ag6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                zd4.g(e, true);
            }
        } else if (i == 5) {
            ag6Var.C0(false);
        } else if (i == 6) {
            ag6Var.B0(null);
        } else if ((i == 2 || i == 3 || i == 4) && ag6Var.F != null) {
            ag6Var.D0();
            m35 m35Var = ag6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            m35Var.j(i2);
        }
    }
}
