package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nd2 implements View.OnClickListener {
    public final byte a;
    public final xd2 b;

    public nd2(xd2 xd2Var, byte b) {
        this.a = b;
        this.b = xd2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xd2 xd2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xd2Var.getParentActivity());
                String M0 = uo6.M0(2131689472, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                if (xd2Var.e0) {
                    efVar.X = cn.W2(uo6.a0("RevokeLinkAlertChannel", null, 2131745582, xd2Var.getMessagesController().S2 + "/" + fh2.K(currentChannel, false), currentChannel.title));
                } else {
                    efVar.X = cn.W2(uo6.a0("RevokeLinkAlert", null, 2131745583, xd2Var.getMessagesController().S2 + "/" + fh2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131745585, null), new jb2(xd2Var, currentChannel, (byte) 2));
                xd2Var.showDialog(efVar);
                return;
            case 1:
                if (!xd2Var.Z) {
                    xd2Var.Z = true;
                    xd2Var.p0();
                    return;
                }
                return;
            case 2:
                if (xd2Var.Z) {
                    if (!xd2Var.g0) {
                        xd2Var.n0();
                        return;
                    }
                    xd2Var.Z = false;
                    xd2Var.p0();
                    return;
                }
                return;
            case 3:
                nx6 nx6Var = new nx6(xd2Var.d0, 0, 0L);
                nx6Var.t0(xd2Var.c0, xd2Var.p0);
                xd2Var.presentFragment(nx6Var);
                return;
            default:
                boolean z = !xd2Var.f0;
                xd2Var.f0 = z;
                ((a4c) view).setChecked(z);
                return;
        }
    }
}
