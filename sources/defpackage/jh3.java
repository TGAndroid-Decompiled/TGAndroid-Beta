package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class jh3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public u99 d;
    public az9 e;
    public int f;
    public final kh3 h;

    public jh3(kh3 kh3Var, Context context) {
        super(context);
        this.h = kh3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        jh3 jh3Var;
        super.setTranslationX(f);
        kh3 kh3Var = this.h;
        jh3[] jh3VarArr = kh3Var.f;
        if (kh3Var.n && (jh3Var = jh3VarArr[0]) == this) {
            kh3Var.e.i(Math.abs(jh3Var.getTranslationX()) / jh3VarArr[0].getMeasuredWidth(), jh3VarArr[1].f);
        }
    }
}
