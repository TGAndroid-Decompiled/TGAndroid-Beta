package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class kl3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public bn9 d;
    public mca e;
    public int f;
    public final ll3 h;

    public kl3(ll3 ll3Var, Context context) {
        super(context);
        this.h = ll3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        kl3 kl3Var;
        super.setTranslationX(f);
        ll3 ll3Var = this.h;
        kl3[] kl3VarArr = ll3Var.f;
        if (ll3Var.n && (kl3Var = kl3VarArr[0]) == this) {
            ll3Var.e.j(Math.abs(kl3Var.getTranslationX()) / kl3VarArr[0].getMeasuredWidth(), kl3VarArr[1].f);
        }
    }
}
