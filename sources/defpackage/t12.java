package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class t12 extends vqc {
    public final u12 o1;

    public t12(u12 u12Var, Context context, e eVar, jrc jrcVar, h8c h8cVar) {
        super(context, eVar, jrcVar, h8cVar);
        this.o1 = u12Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        a22 a22Var = chatActivityEnterView.R3;
        if (a22Var != null) {
            a22Var.l(false);
        }
    }
}
