package defpackage;

import android.content.Intent;
import android.net.Uri;
public final class fj6 extends c6 {
    public final qj6 a;

    public fj6(qj6 qj6Var) {
        this.a = qj6Var;
    }

    @Override
    public final void b(int i) {
        qj6 qj6Var = this.a;
        if (i == -1) {
            qj6Var.finishFragment();
            return;
        }
        int i2 = 1;
        if (i == 1) {
            try {
                t0c t0cVar = qj6Var.M0.k.media.geo;
                double d = t0cVar.lat;
                double d2 = t0cVar._long;
                qj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } else if (i == 5) {
            qj6Var.K0(false);
        } else if (i == 6) {
            qj6Var.J0(null);
        } else if ((i == 2 || i == 3 || i == 4) && qj6Var.I != null) {
            qj6Var.L0();
            j85 j85Var = qj6Var.I;
            if (i != 3) {
                if (i == 4) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
            }
            j85Var.j(i2);
        }
    }
}
