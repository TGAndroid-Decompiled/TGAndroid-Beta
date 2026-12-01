package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ez1 extends rac {
    public final fz1 l1;

    public ez1(fz1 fz1Var, Context context, e eVar, fbc fbcVar, ysb ysbVar) {
        super(context, eVar, fbcVar, ysbVar);
        this.l1 = fz1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.p(false);
        }
    }
}
