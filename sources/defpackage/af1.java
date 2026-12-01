package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class af1 implements hb9 {
    public final jf1 a;

    public af1(jf1 jf1Var) {
        this.a = jf1Var;
    }

    @Override
    public final void c(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof ff1;
        jf1 jf1Var = this.a;
        if (z) {
            ff1 ff1Var = (ff1) view;
            TLRPC.TL_username tL_username = ff1Var.w;
            if (tL_username != null && !ff1Var.r) {
                if (tL_username.editable && jf1Var.y == 0) {
                    jf1Var.b.C0(0);
                    jf1Var.c0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jf1Var.getResourceProvider(), jf1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743311;
                } else {
                    i2 = 2131743318;
                }
                String M0 = ve6.M0(i2, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743309;
                } else {
                    i3 = 2131743316;
                }
                hdVar.U = ve6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749071;
                } else {
                    i4 = 2131745073;
                }
                alertDialog$Builder.j(ve6.M0(i4, null), new zm(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(ve6.M0(2131752562, null), new cn0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof df1) {
            jf1Var.c0(true);
        }
    }
}
