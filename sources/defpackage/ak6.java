package defpackage;

import android.content.Intent;
import android.net.Uri;
public final class ak6 extends c6 {
    public final lk6 a;

    public ak6(lk6 lk6Var) {
        this.a = lk6Var;
    }

    @Override
    public final void b(int i) {
        lk6 lk6Var = this.a;
        if (i == -1) {
            lk6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                k3c k3cVar = lk6Var.M0.k.media.geo;
                double d = k3cVar.lat;
                double d2 = k3cVar._long;
                lk6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } else if (i == 5) {
            lk6Var.K0(false);
        } else if (i == 6) {
            lk6Var.J0(null);
        } else if ((i == 2 || i == 3 || i == 4) && lk6Var.I != null) {
            lk6Var.L0();
            k85 k85Var = lk6Var.I;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            k85Var.j(i2);
        }
    }
}
