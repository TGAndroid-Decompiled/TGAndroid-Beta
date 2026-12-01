package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class pf6 extends d6 {
    public final bg6 a;

    public pf6(bg6 bg6Var) {
        this.a = bg6Var;
    }

    @Override
    public final void b(int i) {
        bg6 bg6Var = this.a;
        if (i == -1) {
            bg6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = bg6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                bg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                ae4.g(e, true);
            }
        } else if (i == 5) {
            bg6Var.B0(false);
        } else if (i == 6) {
            bg6Var.A0(null);
        } else if ((i == 2 || i == 3 || i == 4) && bg6Var.F != null) {
            bg6Var.C0();
            n35 n35Var = bg6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            n35Var.j(i2);
        }
    }
}
