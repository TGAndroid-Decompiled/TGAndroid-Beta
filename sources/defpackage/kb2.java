package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kb2 implements View.OnClickListener {
    public final byte a;
    public final ub2 b;

    public kb2(ub2 ub2Var, byte b) {
        this.a = b;
        this.b = ub2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ub2 ub2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ub2Var.getParentActivity());
                String M0 = hi6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (ub2Var.b0) {
                    deVar.U = bm.V2(hi6.a0("RevokeLinkAlertChannel", null, 2131745660, ub2Var.getMessagesController().P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
                } else {
                    deVar.U = bm.V2(hi6.a0("RevokeLinkAlert", null, 2131745661, ub2Var.getMessagesController().P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.j(hi6.M0(2131745663, null), new l92(ub2Var, currentChannel, (byte) 2));
                ub2Var.showDialog(deVar);
                return;
            case 1:
                if (!ub2Var.W) {
                    ub2Var.W = true;
                    ub2Var.i0();
                    return;
                }
                return;
            case 2:
                if (ub2Var.W) {
                    if (!ub2Var.d0) {
                        ub2Var.g0();
                        return;
                    }
                    ub2Var.W = false;
                    ub2Var.i0();
                    return;
                }
                return;
            case 3:
                vq6 vq6Var = new vq6(ub2Var.a0, 0, 0L);
                vq6Var.n0(ub2Var.Z, ub2Var.m0);
                ub2Var.presentFragment(vq6Var);
                return;
            default:
                boolean z = !ub2Var.c0;
                ub2Var.c0 = z;
                ((avb) view).setChecked(z);
                return;
        }
    }
}
