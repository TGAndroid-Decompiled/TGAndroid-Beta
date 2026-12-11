package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vf1 implements me9 {
    public final eg1 a;

    public vf1(eg1 eg1Var) {
        this.a = eg1Var;
    }

    @Override
    public final void d(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof ag1;
        eg1 eg1Var = this.a;
        if (z) {
            ag1 ag1Var = (ag1) view;
            TLRPC.TL_username tL_username = ag1Var.w;
            if (tL_username != null && !ag1Var.r) {
                if (tL_username.editable && eg1Var.y == 0) {
                    eg1Var.b.C0(0);
                    eg1Var.e0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eg1Var.getResourceProvider(), eg1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743238;
                } else {
                    i2 = 2131743245;
                }
                String M0 = jh6.M0(i2, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743236;
                } else {
                    i3 = 2131743243;
                }
                ceVar.U = jh6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749055;
                } else {
                    i4 = 2131745003;
                }
                alertDialog$Builder.j(jh6.M0(i4, null), new zn(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(jh6.M0(2131752564, null), new ao0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof yf1) {
            eg1Var.e0(true);
        }
    }
}
