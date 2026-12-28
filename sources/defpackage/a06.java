package defpackage;

import android.content.Context;
public final class a06 extends jge {
    public final b06 H;
    public final qu3 x;
    public boolean y;

    public a06(b06 b06Var, Context context) {
        super(context);
        this.H = b06Var;
        this.x = new qu3(this, (byte) 21);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qu3 qu3Var = this.x;
        nm.r(qu3Var);
        if (this.y) {
            nm.i3(qu3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.x);
    }
}
