package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ma2 implements View.OnClickListener {
    public final byte a;
    public final wa2 b;

    public ma2(wa2 wa2Var, byte b) {
        this.a = b;
        this.b = wa2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wa2 wa2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((jb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wa2Var.getParentActivity());
                String M0 = ue6.M0(2131689472, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                if (wa2Var.b0) {
                    hdVar.U = gl.T2(ue6.a0("RevokeLinkAlertChannel", null, 2131745740, wa2Var.getMessagesController().N2 + "/" + ae2.K(currentChannel, false), currentChannel.title));
                } else {
                    hdVar.U = gl.T2(ue6.a0("RevokeLinkAlert", null, 2131745741, wa2Var.getMessagesController().N2 + "/" + ae2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131745743, null), new r82(wa2Var, currentChannel, (byte) 2));
                wa2Var.showDialog(hdVar);
                return;
            case 1:
                if (!wa2Var.W) {
                    wa2Var.W = true;
                    wa2Var.g0();
                    return;
                }
                return;
            case 2:
                if (wa2Var.W) {
                    if (!wa2Var.d0) {
                        wa2Var.e0();
                        return;
                    }
                    wa2Var.W = false;
                    wa2Var.g0();
                    return;
                }
                return;
            case 3:
                in6 in6Var = new in6(wa2Var.a0, 0, 0L);
                in6Var.l0(wa2Var.Z, wa2Var.m0);
                wa2Var.presentFragment(in6Var);
                return;
            default:
                boolean z = !wa2Var.c0;
                wa2Var.c0 = z;
                ((wpb) view).setChecked(z);
                return;
        }
    }
}
