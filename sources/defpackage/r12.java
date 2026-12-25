package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class r12 extends mpc {
    public final s12 o1;

    public r12(s12 s12Var, Context context, e eVar, aqc aqcVar, z6c z6cVar) {
        super(context, eVar, aqcVar, z6cVar);
        this.o1 = s12Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.l(false);
        }
    }
}
