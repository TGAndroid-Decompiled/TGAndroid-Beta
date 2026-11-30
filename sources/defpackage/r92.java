package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class r92 implements View.OnClickListener {
    public final byte a;
    public final ba2 b;

    public r92(ba2 ba2Var, byte b) {
        this.a = b;
        this.b = ba2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ba2 ba2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((jb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ba2Var.getParentActivity());
                String M0 = sc6.M0(2131689472, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                if (ba2Var.b0) {
                    hdVar.U = gl.T2(sc6.a0("RevokeLinkAlertChannel", null, 2131745740, ba2Var.getMessagesController().N2 + "/" + fd2.K(currentChannel, false), currentChannel.title));
                } else {
                    hdVar.U = gl.T2(sc6.a0("RevokeLinkAlert", null, 2131745741, ba2Var.getMessagesController().N2 + "/" + fd2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.j(sc6.M0(2131745743, null), new w72(ba2Var, currentChannel, (byte) 2));
                ba2Var.showDialog(hdVar);
                return;
            case 1:
                if (!ba2Var.W) {
                    ba2Var.W = true;
                    ba2Var.f0();
                    return;
                }
                return;
            case 2:
                if (ba2Var.W) {
                    if (!ba2Var.d0) {
                        ba2Var.d0();
                        return;
                    }
                    ba2Var.W = false;
                    ba2Var.f0();
                    return;
                }
                return;
            case 3:
                hl6 hl6Var = new hl6(ba2Var.a0, 0, 0L);
                hl6Var.k0(ba2Var.Z, ba2Var.m0);
                ba2Var.presentFragment(hl6Var);
                return;
            default:
                boolean z = !ba2Var.c0;
                ba2Var.c0 = z;
                ((lnb) view).setChecked(z);
                return;
        }
    }
}
