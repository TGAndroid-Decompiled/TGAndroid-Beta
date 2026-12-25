package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ph1 implements in9 {
    public final yh1 a;

    public ph1(yh1 yh1Var) {
        this.a = yh1Var;
    }

    @Override
    public final void d(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof uh1;
        yh1 yh1Var = this.a;
        if (z) {
            uh1 uh1Var = (uh1) view;
            TLRPC.TL_username tL_username = uh1Var.w;
            if (tL_username != null && !uh1Var.r) {
                if (tL_username.editable && yh1Var.y == 0) {
                    yh1Var.b.E0(0);
                    yh1Var.k0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yh1Var.getResourceProvider(), yh1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743113;
                } else {
                    i2 = 2131743120;
                }
                String M0 = uo6.M0(i2, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                if (tL_username.active) {
                    i3 = 2131743111;
                } else {
                    i3 = 2131743118;
                }
                efVar.X = uo6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131748967;
                } else {
                    i4 = 2131744909;
                }
                alertDialog$Builder.j(uo6.M0(i4, null), new cp(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(uo6.M0(2131752532, null), new oo0((byte) 22));
                alertDialog$Builder.o();
            }
        } else if (view instanceof sh1) {
            yh1Var.k0(true);
        }
    }
}
