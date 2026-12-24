package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rh1 implements io9 {
    public final ai1 a;

    public rh1(ai1 ai1Var) {
        this.a = ai1Var;
    }

    @Override
    public final void d(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof wh1;
        ai1 ai1Var = this.a;
        if (z) {
            wh1 wh1Var = (wh1) view;
            TLRPC.TL_username tL_username = wh1Var.w;
            if (tL_username != null && !wh1Var.r) {
                if (tL_username.editable && ai1Var.y == 0) {
                    ai1Var.b.E0(0);
                    ai1Var.k0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ai1Var.getResourceProvider(), ai1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743110;
                } else {
                    i2 = 2131743117;
                }
                String M0 = xo6.M0(i2, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                if (tL_username.active) {
                    i3 = 2131743108;
                } else {
                    i3 = 2131743115;
                }
                efVar.X = xo6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131748964;
                } else {
                    i4 = 2131744906;
                }
                alertDialog$Builder.j(xo6.M0(i4, null), new cp(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(xo6.M0(2131752532, null), new po0((byte) 22));
                alertDialog$Builder.o();
            }
        } else if (view instanceof uh1) {
            ai1Var.k0(true);
        }
    }
}
