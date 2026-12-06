package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tf1 implements qd9 {
    public final cg1 a;

    public tf1(cg1 cg1Var) {
        this.a = cg1Var;
    }

    @Override
    public final void d(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof yf1;
        cg1 cg1Var = this.a;
        if (z) {
            yf1 yf1Var = (yf1) view;
            TLRPC.TL_username tL_username = yf1Var.w;
            if (tL_username != null && !yf1Var.r) {
                if (tL_username.editable && cg1Var.y == 0) {
                    cg1Var.b.C0(0);
                    cg1Var.d0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cg1Var.getResourceProvider(), cg1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743261;
                } else {
                    i2 = 2131743268;
                }
                String M0 = fg6.M0(i2, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743259;
                } else {
                    i3 = 2131743266;
                }
                wdVar.U = fg6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749072;
                } else {
                    i4 = 2131745026;
                }
                alertDialog$Builder.j(fg6.M0(i4, null), new sn(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(fg6.M0(2131752563, null), new un0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof wf1) {
            cg1Var.d0(true);
        }
    }
}
