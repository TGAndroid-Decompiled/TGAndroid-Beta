package defpackage;

import android.content.Context;
public final class sa7 extends ld2 {
    public int Pd;
    public int Qd;
    public int Rd;
    public final ta7 Sd;

    public sa7(ta7 ta7Var, Context context, int i, stb stbVar) {
        super(context, i, true, null, stbVar);
        this.Sd = ta7Var;
        this.Pd = Integer.MAX_VALUE;
        this.Qd = Integer.MAX_VALUE;
        this.Rd = -1;
    }

    @Override
    public final eva Y2() {
        return eva.d(1, this, this.Sd.F);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int e1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.yb.x0 && i2 != 0 && this.Pd != Integer.MAX_VALUE && i4 != 0 && this.Qd != Integer.MAX_VALUE) {
            int i5 = this.Rd;
            int i6 = 0;
            if (getMessageObject() == null) {
                e1 = 0;
            } else {
                e1 = getMessageObject().e1();
            }
            if (i5 == e1) {
                if (!this.Sd.A0) {
                    setTranslationY(-(i2 - this.Pd));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(j63.h).start();
                }
                this.Pd = getTop();
                this.Qd = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().e1();
                }
                this.Rd = i6;
            }
        }
    }
}
