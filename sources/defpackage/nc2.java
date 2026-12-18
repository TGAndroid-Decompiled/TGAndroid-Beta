package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nc2 implements View.OnClickListener {
    public final byte a;
    public final xc2 b;

    public nc2(xc2 xc2Var, byte b) {
        this.a = b;
        this.b = xc2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xc2 xc2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xc2Var.getParentActivity());
                String M0 = on6.M0(2131689472, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                if (xc2Var.e0) {
                    eeVar.X = cm.V2(on6.a0("RevokeLinkAlertChannel", null, 2131745624, xc2Var.getMessagesController().S2 + "/" + dg2.K(currentChannel, false), currentChannel.title));
                } else {
                    eeVar.X = cm.V2(on6.a0("RevokeLinkAlert", null, 2131745625, xc2Var.getMessagesController().S2 + "/" + dg2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(on6.M0(2131745627, null), new oa2(xc2Var, currentChannel, (byte) 2));
                xc2Var.showDialog(eeVar);
                return;
            case 1:
                if (!xc2Var.Z) {
                    xc2Var.Z = true;
                    xc2Var.o0();
                    return;
                }
                return;
            case 2:
                if (xc2Var.Z) {
                    if (!xc2Var.g0) {
                        xc2Var.m0();
                        return;
                    }
                    xc2Var.Z = false;
                    xc2Var.o0();
                    return;
                }
                return;
            case 3:
                fw6 fw6Var = new fw6(xc2Var.d0, 0, 0L);
                fw6Var.t0(xc2Var.c0, xc2Var.p0);
                xc2Var.presentFragment(fw6Var);
                return;
            default:
                boolean z = !xc2Var.f0;
                xc2Var.f0 = z;
                ((f3c) view).setChecked(z);
                return;
        }
    }
}
