package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class pz1 extends p8c {
    public final qz1 p1;

    public pz1(qz1 qz1Var, Context context, e eVar, e9c e9cVar, wqb wqbVar) {
        super(context, eVar, e9cVar, wqbVar);
        this.p1 = qz1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.p1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.p(false);
        }
    }
}
