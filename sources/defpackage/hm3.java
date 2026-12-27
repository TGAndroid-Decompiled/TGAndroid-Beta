package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class hm3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public oo9 d;
    public tda e;
    public int f;
    public final im3 h;

    public hm3(im3 im3Var, Context context) {
        super(context);
        this.h = im3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        hm3 hm3Var;
        super.setTranslationX(f);
        im3 im3Var = this.h;
        hm3[] hm3VarArr = im3Var.f;
        if (im3Var.n && (hm3Var = hm3VarArr[0]) == this) {
            im3Var.e.j(Math.abs(hm3Var.getTranslationX()) / hm3VarArr[0].getMeasuredWidth(), hm3VarArr[1].f);
        }
    }
}
