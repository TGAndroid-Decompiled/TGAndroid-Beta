package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fb2 implements View.OnClickListener {
    public final byte a;
    public final nb2 b;

    public fb2(nb2 nb2Var, byte b) {
        this.a = b;
        this.b = nb2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nb2 nb2Var = this.b;
        switch (b) {
            case 0:
                tub currentChannel = ((lb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nb2Var.getParentActivity());
                String M0 = ki6.M0(2131689472, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (nb2Var.e0) {
                    zeVar.X = nm.X2(ki6.a0("RevokeLinkAlertChannel", null, 2131745582, nb2Var.getMessagesController().S2 + "/" + pe2.K(currentChannel, false), currentChannel.title));
                } else {
                    zeVar.X = nm.X2(ki6.a0("RevokeLinkAlert", null, 2131745583, nb2Var.getMessagesController().S2 + "/" + pe2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131745585, null), new e92(nb2Var, currentChannel, (byte) 2));
                nb2Var.showDialog(zeVar);
                return;
            case 1:
                if (!nb2Var.Z) {
                    nb2Var.Z = true;
                    nb2Var.q0();
                    return;
                }
                return;
            case 2:
                if (nb2Var.Z) {
                    if (!nb2Var.g0) {
                        nb2Var.o0();
                        return;
                    }
                    nb2Var.Z = false;
                    nb2Var.q0();
                    return;
                }
                return;
            case 3:
                xq6 xq6Var = new xq6(nb2Var.d0, 0, 0L);
                xq6Var.u0(nb2Var.c0, nb2Var.p0);
                nb2Var.presentFragment(xq6Var);
                return;
            default:
                boolean z = !nb2Var.f0;
                nb2Var.f0 = z;
                ((xfe) view).setChecked(z);
                return;
        }
    }
}
