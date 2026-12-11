package defpackage;

import android.content.Context;
public final class cc7 extends td2 {
    public int Yd;
    public int Zd;
    public int ae;
    public final dc7 be;

    public cc7(dc7 dc7Var, Context context, int i, ewb ewbVar) {
        super(context, i, true, null, ewbVar);
        this.be = dc7Var;
        this.Yd = Integer.MAX_VALUE;
        this.Zd = Integer.MAX_VALUE;
        this.ae = -1;
    }

    @Override
    public final pxa a3() {
        return pxa.d(1, this, this.be.F);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int f1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.xb.x0 && i2 != 0 && this.Yd != Integer.MAX_VALUE && i4 != 0 && this.Zd != Integer.MAX_VALUE) {
            int i5 = this.ae;
            int i6 = 0;
            if (getMessageObject() == null) {
                f1 = 0;
            } else {
                f1 = getMessageObject().f1();
            }
            if (i5 == f1) {
                if (!this.be.A0) {
                    setTranslationY(-(i2 - this.Yd));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(r63.h).start();
                }
                this.Yd = getTop();
                this.Zd = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().f1();
                }
                this.ae = i6;
            }
        }
    }
}
