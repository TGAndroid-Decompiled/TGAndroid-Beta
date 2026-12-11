package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ch8 extends FrameLayout {
    public vg8 a;
    public FrameLayout b;
    public a c;
    public ye9 d;
    public int e;
    public final dh8 f;

    public ch8(dh8 dh8Var, Context context) {
        super(context);
        this.f = dh8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        ch8 ch8Var;
        super.setTranslationX(f);
        dh8 dh8Var = this.f;
        ch8[] ch8VarArr = dh8Var.n;
        if (dh8Var.s && (ch8Var = ch8VarArr[0]) == this) {
            dh8Var.h.j(Math.abs(ch8Var.getTranslationX()) / ch8VarArr[0].getMeasuredWidth(), ch8VarArr[1].e);
        }
    }
}
