package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ei3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public ce9 d;
    public j3a e;
    public int f;
    public final fi3 h;

    public ei3(fi3 fi3Var, Context context) {
        super(context);
        this.h = fi3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        ei3 ei3Var;
        super.setTranslationX(f);
        fi3 fi3Var = this.h;
        ei3[] ei3VarArr = fi3Var.f;
        if (fi3Var.n && (ei3Var = ei3VarArr[0]) == this) {
            fi3Var.e.i(Math.abs(ei3Var.getTranslationX()) / ei3VarArr[0].getMeasuredWidth(), ei3VarArr[1].f);
        }
    }
}
