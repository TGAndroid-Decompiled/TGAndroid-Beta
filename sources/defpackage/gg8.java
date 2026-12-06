package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class gg8 extends FrameLayout {
    public zf8 a;
    public FrameLayout b;
    public a c;
    public ce9 d;
    public int e;
    public final hg8 f;

    public gg8(hg8 hg8Var, Context context) {
        super(context);
        this.f = hg8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        gg8 gg8Var;
        super.setTranslationX(f);
        hg8 hg8Var = this.f;
        gg8[] gg8VarArr = hg8Var.n;
        if (hg8Var.s && (gg8Var = gg8VarArr[0]) == this) {
            hg8Var.h.i(Math.abs(gg8Var.getTranslationX()) / gg8VarArr[0].getMeasuredWidth(), gg8VarArr[1].e);
        }
    }
}
