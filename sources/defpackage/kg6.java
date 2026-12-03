package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class kg6 extends d6 {
    public final wg6 a;

    public kg6(wg6 wg6Var) {
        this.a = wg6Var;
    }

    @Override
    public final void b(int i) {
        wg6 wg6Var = this.a;
        if (i == -1) {
            wg6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = wg6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                wg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } else if (i == 5) {
            wg6Var.C0(false);
        } else if (i == 6) {
            wg6Var.B0(null);
        } else if ((i == 2 || i == 3 || i == 4) && wg6Var.F != null) {
            wg6Var.D0();
            i45 i45Var = wg6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            i45Var.j(i2);
        }
    }
}
