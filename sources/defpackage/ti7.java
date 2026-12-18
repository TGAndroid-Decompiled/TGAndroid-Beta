package defpackage;

import android.content.Context;
public final class ti7 extends bf2 {
    public int qe;
    public int re;
    public int se;
    public final ui7 te;

    public ti7(ui7 ui7Var, Context context, int i, f6c f6cVar) {
        super(context, i, true, null, f6cVar);
        this.te = ui7Var;
        this.qe = Integer.MAX_VALUE;
        this.re = Integer.MAX_VALUE;
        this.se = -1;
    }

    @Override
    public final a7b b3() {
        return a7b.d(1, this, this.te.I);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int f1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Hb.x0 && i2 != 0 && this.qe != Integer.MAX_VALUE && i4 != 0 && this.re != Integer.MAX_VALUE) {
            int i5 = this.se;
            int i6 = 0;
            if (getMessageObject() == null) {
                f1 = 0;
            } else {
                f1 = getMessageObject().f1();
            }
            if (i5 == f1) {
                if (!this.te.D0) {
                    setTranslationY(-(i2 - this.qe));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(i83.h).start();
                }
                this.qe = getTop();
                this.re = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().f1();
                }
                this.se = i6;
            }
        }
    }
}
