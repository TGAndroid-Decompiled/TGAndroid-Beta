package defpackage;

import android.content.Context;
public final class ta7 extends md2 {
    public int Pd;
    public int Qd;
    public int Rd;
    public final ua7 Sd;

    public ta7(ua7 ua7Var, Context context, int i, stb stbVar) {
        super(context, i, true, null, stbVar);
        this.Sd = ua7Var;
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
        int f1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.yb.x0 && i2 != 0 && this.Pd != Integer.MAX_VALUE && i4 != 0 && this.Qd != Integer.MAX_VALUE) {
            int i5 = this.Rd;
            int i6 = 0;
            if (getMessageObject() == null) {
                f1 = 0;
            } else {
                f1 = getMessageObject().f1();
            }
            if (i5 == f1) {
                if (!this.Sd.A0) {
                    setTranslationY(-(i2 - this.Pd));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(k63.h).start();
                }
                this.Pd = getTop();
                this.Qd = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().f1();
                }
                this.Rd = i6;
            }
        }
    }
}
