package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nf1 implements zb9 {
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
                    i2 = 2131743305;
                } else {
                    i2 = 2131743312;
                }
                String M0 = of6.M0(i2, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743303;
                } else {
                    i3 = 2131743310;
                }
                pdVar.U = of6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749071;
                } else {
                    i4 = 2131745068;
                }
                alertDialog$Builder.j(of6.M0(i4, null), new mn(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(of6.M0(2131752562, null), new on0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof qf1) {
            wf1Var.d0(true);
        }
    }
}
