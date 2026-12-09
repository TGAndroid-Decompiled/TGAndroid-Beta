package defpackage;

import android.content.Context;
public final class oc7 extends vd2 {
    public int Nd;
    public int Od;
    public int Pd;
    public final pc7 Qd;

    public oc7(pc7 pc7Var, Context context, int i, iwb iwbVar) {
        super(context, i, true, null, iwbVar);
        this.Qd = pc7Var;
        this.Nd = Integer.MAX_VALUE;
        this.Od = Integer.MAX_VALUE;
        this.Pd = -1;
    }

    @Override
    public final vxa W2() {
        return vxa.d(1, this, this.Qd.F);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int f1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.xb.x0 && i2 != 0 && this.Nd != Integer.MAX_VALUE && i4 != 0 && this.Od != Integer.MAX_VALUE) {
            int i5 = this.Pd;
            int i6 = 0;
            if (getMessageObject() == null) {
                f1 = 0;
            } else {
                f1 = getMessageObject().f1();
            }
            if (i5 == f1) {
                if (!this.Qd.A0) {
                    setTranslationY(-(i2 - this.Nd));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(t63.h).start();
                }
                this.Nd = getTop();
                this.Od = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().f1();
                }
                this.Pd = i6;
            }
        }
    }
}
