package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nf1 implements hd9 {
    public final wf1 a;

    public nf1(wf1 wf1Var) {
        this.a = wf1Var;
    }

    @Override
    public final void c(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof sf1;
        wf1 wf1Var = this.a;
        if (z) {
            sf1 sf1Var = (sf1) view;
            TLRPC.TL_username tL_username = sf1Var.w;
            if (tL_username != null && !sf1Var.r) {
                if (tL_username.editable && wf1Var.y == 0) {
                    wf1Var.b.C0(0);
                    wf1Var.d0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wf1Var.getResourceProvider(), wf1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743260;
                } else {
                    i2 = 2131743267;
                }
                String M0 = ag6.M0(i2, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743258;
                } else {
                    i3 = 2131743265;
                }
                qdVar.U = ag6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749071;
                } else {
                    i4 = 2131745025;
                }
                alertDialog$Builder.j(ag6.M0(i4, null), new nn(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(ag6.M0(2131752562, null), new pn0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof qf1) {
            wf1Var.d0(true);
        }
    }
}
