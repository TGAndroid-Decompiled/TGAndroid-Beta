package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sz1 extends nbc {
    public final tz1 l1;

    public sz1(tz1 tz1Var, Context context, e eVar, bcc bccVar, stb stbVar) {
        super(context, eVar, bccVar, stbVar);
        this.l1 = tz1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var != null) {
            a02Var.o(false);
        }
    }
}
