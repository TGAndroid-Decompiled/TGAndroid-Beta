package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class oc2 extends d6 {
    public final Context a;
    public final xc2 b;

    public oc2(xc2 xc2Var, Context context) {
        this.b = xc2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        xc2 xc2Var = this.b;
        if (i == -1) {
            xc2Var.finishFragment();
        } else if (i == 1) {
            c3b c3bVar = xc2Var.r;
            if (c3bVar == null || !c3bVar.y.f) {
                String K = dg2.K(xc2Var.b0, false);
                if (xc2Var.Z && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xc2Var.getResourceProvider(), this.a);
                    if (xc2Var.e0) {
                        i2 = 2131748384;
                    } else {
                        i2 = 2131748382;
                    }
                    String M0 = on6.M0(i2, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    if (xc2Var.e0) {
                        i3 = 2131748385;
                    } else {
                        i3 = 2131748383;
                    }
                    eeVar.X = cm.V2(on6.a0(null, null, i3, ny6.o(xc2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(on6.M0(2131751730, null), new wf1(this, (byte) 21));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    xc2Var.showDialog(eeVar);
                    return;
                }
                xc2Var.l0();
            }
        }
    }
}
