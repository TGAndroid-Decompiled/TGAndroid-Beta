package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class re6 extends d6 {
    public final df6 a;

    public re6(df6 df6Var) {
        this.a = df6Var;
    }

    @Override
    public final void b(int i) {
        df6 df6Var = this.a;
        if (i == -1) {
            df6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = df6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                df6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } else if (i == 5) {
            df6Var.B0(false);
        } else if (i == 6) {
            df6Var.A0(null);
        } else if ((i == 2 || i == 3 || i == 4) && df6Var.F != null) {
            df6Var.C0();
            p25 p25Var = df6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            p25Var.j(i2);
        }
    }
}
