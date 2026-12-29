package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sz1 extends o4f {
    public final tz1 o1;

    public sz1(tz1 tz1Var, Context context, e eVar, y4f y4fVar, ule uleVar) {
        super(context, eVar, y4fVar, uleVar);
        this.o1 = tz1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        zz1 zz1Var = chatActivityEnterView.R3;
        if (zz1Var != null) {
            zz1Var.k(false);
        }
    }
}
