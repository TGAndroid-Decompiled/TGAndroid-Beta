package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ab2 implements View.OnClickListener {
    public final byte a;
    public final kb2 b;

    public ab2(kb2 kb2Var, byte b) {
        this.a = b;
        this.b = kb2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        kb2 kb2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kb2Var.getParentActivity());
                String M0 = qf6.M0(2131689472, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                if (kb2Var.b0) {
                    qdVar.U = pl.U2(qf6.a0("RevokeLinkAlertChannel", null, 2131745733, kb2Var.getMessagesController().P2 + "/" + oe2.K(currentChannel, false), currentChannel.title));
                } else {
                    qdVar.U = pl.U2(qf6.a0("RevokeLinkAlert", null, 2131745734, kb2Var.getMessagesController().P2 + "/" + oe2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.j(qf6.M0(2131745736, null), new f92(kb2Var, currentChannel, (byte) 2));
                kb2Var.showDialog(qdVar);
                return;
            case 1:
                if (!kb2Var.W) {
                    kb2Var.W = true;
                    kb2Var.h0();
                    return;
                }
                return;
            case 2:
                if (kb2Var.W) {
                    if (!kb2Var.d0) {
                        kb2Var.f0();
                        return;
                    }
                    kb2Var.W = false;
                    kb2Var.h0();
                    return;
                }
                return;
            case 3:
                do6 do6Var = new do6(kb2Var.a0, 0, 0L);
                do6Var.m0(kb2Var.Z, kb2Var.m0);
                kb2Var.presentFragment(do6Var);
                return;
            default:
                boolean z = !kb2Var.c0;
                kb2Var.c0 = z;
                ((uqb) view).setChecked(z);
                return;
        }
    }
}
