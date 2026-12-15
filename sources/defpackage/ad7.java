package defpackage;

import android.content.Context;
public final class ad7 extends yd2 {
    public int je;
    public int ke;
    public int le;
    public final bd7 me;

    public ad7(bd7 bd7Var, Context context, int i, yxb yxbVar) {
        super(context, i, true, null, yxbVar);
        this.me = bd7Var;
        this.je = Integer.MAX_VALUE;
        this.ke = Integer.MAX_VALUE;
        this.le = -1;
    }

    @Override
    public final bza Z2() {
        return bza.d(1, this, this.me.F);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int f1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Ab.x0 && i2 != 0 && this.je != Integer.MAX_VALUE && i4 != 0 && this.ke != Integer.MAX_VALUE) {
            int i5 = this.le;
            int i6 = 0;
            if (getMessageObject() == null) {
                f1 = 0;
            } else {
                f1 = getMessageObject().f1();
            }
            if (i5 == f1) {
                if (!this.me.A0) {
                    setTranslationY(-(i2 - this.je));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(f73.h).start();
                }
                this.je = getTop();
                this.ke = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().f1();
                }
                this.le = i6;
            }
        }
    }
}
