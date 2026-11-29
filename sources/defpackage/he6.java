package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class he6 extends d6 {
    public final te6 a;

    public he6(te6 te6Var) {
        this.a = te6Var;
    }

    @Override
    public final void b(int i) {
        te6 te6Var = this.a;
        if (i == -1) {
            te6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = te6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                te6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } else if (i == 5) {
            te6Var.C0(false);
        } else if (i == 6) {
            te6Var.B0(null);
        } else if ((i == 2 || i == 3 || i == 4) && te6Var.F != null) {
            te6Var.D0();
            p25 p25Var = te6Var.F;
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
