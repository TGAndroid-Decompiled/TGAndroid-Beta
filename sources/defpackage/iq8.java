package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class iq8 extends FrameLayout {
    public bq8 a;
    public FrameLayout b;
    public a c;
    public oo9 d;
    public int e;
    public final jq8 f;

    public iq8(jq8 jq8Var, Context context) {
        super(context);
        this.f = jq8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        iq8 iq8Var;
        super.setTranslationX(f);
        jq8 jq8Var = this.f;
        iq8[] iq8VarArr = jq8Var.n;
        if (jq8Var.s && (iq8Var = iq8VarArr[0]) == this) {
            jq8Var.h.j(Math.abs(iq8Var.getTranslationX()) / iq8VarArr[0].getMeasuredWidth(), iq8VarArr[1].e);
        }
    }
}
