package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rz1 extends nbc {
    public final sz1 l1;

    public rz1(sz1 sz1Var, Context context, e eVar, bcc bccVar, stb stbVar) {
        super(context, eVar, bccVar, stbVar);
        this.l1 = sz1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.o(false);
        }
    }
}
