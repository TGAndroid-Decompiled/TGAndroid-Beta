package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rz1 extends w0f {
    public final sz1 o1;

    public rz1(sz1 sz1Var, Context context, e eVar, g1f g1fVar, wie wieVar) {
        super(context, eVar, g1fVar, wieVar);
        this.o1 = sz1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        yz1 yz1Var = chatActivityEnterView.R3;
        if (yz1Var != null) {
            yz1Var.k(false);
        }
    }
}
