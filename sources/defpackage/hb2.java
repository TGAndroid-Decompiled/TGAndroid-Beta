package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hb2 implements View.OnClickListener {
    public final byte a;
    public final rb2 b;

    public hb2(rb2 rb2Var, byte b) {
        this.a = b;
        this.b = rb2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rb2 rb2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((mb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rb2Var.getParentActivity());
                String M0 = jh6.M0(2131689472, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                if (rb2Var.b0) {
                    ceVar.U = am.V2(jh6.a0("RevokeLinkAlertChannel", null, 2131745676, rb2Var.getMessagesController().P2 + "/" + ve2.K(currentChannel, false), currentChannel.title));
                } else {
                    ceVar.U = am.V2(jh6.a0("RevokeLinkAlert", null, 2131745677, rb2Var.getMessagesController().P2 + "/" + ve2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.j(jh6.M0(2131745679, null), new l92(rb2Var, currentChannel, (byte) 2));
                rb2Var.showDialog(ceVar);
                return;
            case 1:
                if (!rb2Var.W) {
                    rb2Var.W = true;
                    rb2Var.i0();
                    return;
                }
                return;
            case 2:
                if (rb2Var.W) {
                    if (!rb2Var.d0) {
                        rb2Var.g0();
                        return;
                    }
                    rb2Var.W = false;
                    rb2Var.i0();
                    return;
                }
                return;
            case 3:
                zp6 zp6Var = new zp6(rb2Var.a0, 0, 0L);
                zp6Var.n0(rb2Var.Z, rb2Var.m0);
                rb2Var.presentFragment(zp6Var);
                return;
            default:
                boolean z = !rb2Var.c0;
                rb2Var.c0 = z;
                ((ftb) view).setChecked(z);
                return;
        }
    }
}
