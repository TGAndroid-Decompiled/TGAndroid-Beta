package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class hi8 extends FrameLayout {
    public ai8 a;
    public FrameLayout b;
    public a c;
    public eg9 d;
    public int e;
    public final ii8 f;

    public hi8(ii8 ii8Var, Context context) {
        super(context);
        this.f = ii8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        hi8 hi8Var;
        super.setTranslationX(f);
        ii8 ii8Var = this.f;
        hi8[] hi8VarArr = ii8Var.n;
        if (ii8Var.s && (hi8Var = hi8VarArr[0]) == this) {
            ii8Var.h.j(Math.abs(hi8Var.getTranslationX()) / hi8VarArr[0].getMeasuredWidth(), hi8VarArr[1].e);
        }
    }
}
