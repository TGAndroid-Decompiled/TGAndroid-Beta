package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class v02 extends qoc {
    public final w02 o1;

    public v02(w02 w02Var, Context context, e eVar, epc epcVar, f6c f6cVar) {
        super(context, eVar, epcVar, f6cVar);
        this.o1 = w02Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.j(false);
        }
    }
}
