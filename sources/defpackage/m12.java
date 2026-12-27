package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class m12 extends z9e {
    public final n12 o1;

    public m12(n12 n12Var, Context context, e eVar, nae naeVar, krd krdVar) {
        super(context, eVar, naeVar, krdVar);
        this.o1 = n12Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        t12 t12Var = chatActivityEnterView.R3;
        if (t12Var != null) {
            t12Var.k(false);
        }
    }
}
