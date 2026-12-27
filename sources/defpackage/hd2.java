package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hd2 implements View.OnClickListener {
    public final byte a;
    public final qd2 b;

    public hd2(qd2 qd2Var, byte b) {
        this.a = b;
        this.b = qd2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qd2 qd2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qd2Var.getParentActivity());
                String M0 = qo6.M0(2131689472, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                if (qd2Var.e0) {
                    dfVar.X = an.X2(qo6.a0("RevokeLinkAlertChannel", null, 2131745582, qd2Var.getMessagesController().S2 + "/" + yg2.K(currentChannel, false), currentChannel.title));
                } else {
                    dfVar.X = an.X2(qo6.a0("RevokeLinkAlert", null, 2131745583, qd2Var.getMessagesController().S2 + "/" + yg2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131745585, null), new eb2(qd2Var, currentChannel, (byte) 2));
                qd2Var.showDialog(dfVar);
                return;
            case 1:
                if (!qd2Var.Z) {
                    qd2Var.Z = true;
                    qd2Var.q0();
                    return;
                }
                return;
            case 2:
                if (qd2Var.Z) {
                    if (!qd2Var.g0) {
                        qd2Var.o0();
                        return;
                    }
                    qd2Var.Z = false;
                    qd2Var.q0();
                    return;
                }
                return;
            case 3:
                jx6 jx6Var = new jx6(qd2Var.d0, 0, 0L);
                jx6Var.u0(qd2Var.c0, qd2Var.p0);
                qd2Var.presentFragment(jx6Var);
                return;
            default:
                boolean z = !qd2Var.f0;
                qd2Var.f0 = z;
                ((lod) view).setChecked(z);
                return;
        }
    }
}
