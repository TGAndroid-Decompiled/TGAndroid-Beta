package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class pz1 extends pic {
    public final qz1 l1;

    public pz1(qz1 qz1Var, Context context, e eVar, djc djcVar, k0c k0cVar) {
        super(context, eVar, djcVar, k0cVar);
        this.l1 = qz1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.n(false);
        }
    }
}
