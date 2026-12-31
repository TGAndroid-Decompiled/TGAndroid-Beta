package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qy1 extends vcf {
    public final ry1 o1;

    public qy1(ry1 ry1Var, Context context, e eVar, edf edfVar, wue wueVar) {
        super(context, eVar, edfVar, wueVar);
        this.o1 = ry1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        vy1 vy1Var = chatActivityEnterView.R3;
        if (vy1Var != null) {
            vy1Var.z(false);
        }
    }
}
