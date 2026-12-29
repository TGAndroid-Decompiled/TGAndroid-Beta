package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gb2 implements View.OnClickListener {
    public final byte a;
    public final ob2 b;

    public gb2(ob2 ob2Var, byte b) {
        this.a = b;
        this.b = ob2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                bxb currentChannel = ((lb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ob2Var.getParentActivity());
                String M0 = fj6.M0(2131689472, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (ob2Var.e0) {
                    zeVar.X = nm.X2(fj6.a0("RevokeLinkAlertChannel", null, 2131745549, ob2Var.getMessagesController().S2 + "/" + qe2.K(currentChannel, false), currentChannel.title));
                } else {
                    zeVar.X = nm.X2(fj6.a0("RevokeLinkAlert", null, 2131745550, ob2Var.getMessagesController().S2 + "/" + qe2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131745552, null), new f92(ob2Var, currentChannel, (byte) 2));
                ob2Var.showDialog(zeVar);
                return;
            case 1:
                if (!ob2Var.Z) {
                    ob2Var.Z = true;
                    ob2Var.q0();
                    return;
                }
                return;
            case 2:
                if (ob2Var.Z) {
                    if (!ob2Var.g0) {
                        ob2Var.o0();
                        return;
                    }
                    ob2Var.Z = false;
                    ob2Var.q0();
                    return;
                }
                return;
            case 3:
                sr6 sr6Var = new sr6(ob2Var.d0, 0, 0L);
                sr6Var.u0(ob2Var.c0, ob2Var.p0);
                ob2Var.presentFragment(sr6Var);
                return;
            default:
                boolean z = !ob2Var.f0;
                ob2Var.f0 = z;
                ((tie) view).setChecked(z);
                return;
        }
    }
}
