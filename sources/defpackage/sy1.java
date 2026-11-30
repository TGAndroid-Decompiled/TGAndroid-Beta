package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 extends f8c {
    public final ty1 p1;

    public sy1(ty1 ty1Var, Context context, e eVar, t8c t8cVar, kqb kqbVar) {
        super(context, eVar, t8cVar, kqbVar);
        this.p1 = ty1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.p1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.p(false);
        }
    }
}
