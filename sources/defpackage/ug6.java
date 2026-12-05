package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class ug6 extends d6 {
    public final gh6 a;

    public ug6(gh6 gh6Var) {
        this.a = gh6Var;
    }

    @Override
    public final void b(int i) {
        gh6 gh6Var = this.a;
        if (i == -1) {
            gh6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                TLRPC.GeoPoint geoPoint = gh6Var.J0.k.media.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                gh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                ef4.g(e, true);
            }
        } else if (i == 5) {
            gh6Var.C0(false);
        } else if (i == 6) {
            gh6Var.B0(null);
        } else if ((i == 2 || i == 3 || i == 4) && gh6Var.F != null) {
            gh6Var.D0();
            q45 q45Var = gh6Var.F;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            q45Var.j(i2);
        }
    }
}
