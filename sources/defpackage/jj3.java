package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class jj3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public kf9 d;
    public sc8 e;
    public int f;
    public final kj3 h;

    public jj3(kj3 kj3Var, Context context) {
        super(context);
        this.h = kj3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        jj3 jj3Var;
        super.setTranslationX(f);
        kj3 kj3Var = this.h;
        jj3[] jj3VarArr = kj3Var.f;
        if (kj3Var.n && (jj3Var = jj3VarArr[0]) == this) {
            kj3Var.e.j(Math.abs(jj3Var.getTranslationX()) / jj3VarArr[0].getMeasuredWidth(), jj3VarArr[1].f);
        }
    }
}
