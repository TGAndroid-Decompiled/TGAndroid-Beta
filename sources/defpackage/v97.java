package defpackage;

import android.content.Context;
public final class v97 extends hc2 {
    public int Ye;
    public int Ze;
    public int af;
    public final w97 bf;

    public v97(w97 w97Var, Context context, int i, wue wueVar) {
        super(context, i, true, null, wueVar);
        this.bf = w97Var;
        this.Ye = Integer.MAX_VALUE;
        this.Ze = Integer.MAX_VALUE;
        this.af = -1;
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final rsa m3() {
        return rsa.d(1, this, this.bf.I);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int j1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Vb.x0 && i2 != 0 && this.Ye != Integer.MAX_VALUE && i4 != 0 && this.Ze != Integer.MAX_VALUE) {
            int i5 = this.af;
            int i6 = 0;
            if (getMessageObject() == null) {
                j1 = 0;
            } else {
                j1 = getMessageObject().j1();
            }
            if (i5 == j1) {
                if (!this.bf.D0) {
                    setTranslationY(-(i2 - this.Ye));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(t43.h).start();
                }
                this.Ye = getTop();
                this.Ze = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().j1();
                }
                this.af = i6;
            }
        }
    }
}
