package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class jg6 extends d6 {
    public final vg6 a;

    public jg6(vg6 vg6Var) {
        this.a = vg6Var;
    }

    @Override
    public final void b(int i) {
        vg6 vg6Var = this.a;
        if (i == -1) {
            vg6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = vg6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } else if (i == 5) {
            vg6Var.C0(false);
        } else if (i == 6) {
            vg6Var.B0(null);
        } else if ((i == 2 || i == 3 || i == 4) && vg6Var.F != null) {
            vg6Var.D0();
            h45 h45Var = vg6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            h45Var.j(i2);
        }
    }
}
