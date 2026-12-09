package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class a02 extends bec {
    public final b02 l1;

    public a02(b02 b02Var, Context context, e eVar, pec pecVar, iwb iwbVar) {
        super(context, eVar, pecVar, iwbVar);
        this.l1 = b02Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.o(false);
        }
    }
}
