package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class k28 extends df9 {
    public final Context c;
    public final m28 d;

    public k28(m28 m28Var, Context context) {
        this.d = m28Var;
        this.c = context;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        float f;
        l28 l28Var = (l28) zf9Var.a;
        ViewGroup.LayoutParams layoutParams = l28Var.getLayoutParams();
        m28 m28Var = this.d;
        layoutParams.height = ((m28Var.getHeight() - m28Var.getPaddingTop()) - m28Var.getPaddingBottom()) / 2;
        le8 le8Var = m28Var.j3;
        if (le8Var != null) {
            l28Var.a = le8Var.b(i);
            l28Var.invalidate();
            if (m28Var.i3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            l28Var.b = f;
            l28Var.invalidate();
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new zf9(new l28(this.d, this.c));
    }
}
