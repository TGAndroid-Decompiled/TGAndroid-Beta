package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tg1 implements pm9 {
    public final ch1 a;

    public tg1(ch1 ch1Var) {
        this.a = ch1Var;
    }

    @Override
    public final void d(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof yg1;
        ch1 ch1Var = this.a;
        if (z) {
            yg1 yg1Var = (yg1) view;
            TLRPC.TL_username tL_username = yg1Var.w;
            if (tL_username != null && !yg1Var.r) {
                if (tL_username.editable && ch1Var.y == 0) {
                    ch1Var.b.E0(0);
                    ch1Var.k0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ch1Var.getResourceProvider(), ch1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743186;
                } else {
                    i2 = 2131743193;
                }
                String M0 = on6.M0(i2, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                if (tL_username.active) {
                    i3 = 2131743184;
                } else {
                    i3 = 2131743191;
                }
                eeVar.X = on6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749010;
                } else {
                    i4 = 2131744951;
                }
                alertDialog$Builder.j(on6.M0(i4, null), new bo(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(on6.M0(2131752564, null), new pn0((byte) 22));
                alertDialog$Builder.o();
            }
        } else if (view instanceof wg1) {
            ch1Var.k0(true);
        }
    }
}
