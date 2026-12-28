package defpackage;

import android.content.Context;
public final class uc7 extends od2 {
    public int Ke;
    public int Le;
    public int Me;
    public final vc7 Ne;

    public uc7(vc7 vc7Var, Context context, int i, wie wieVar) {
        super(context, i, true, null, wieVar);
        this.Ne = vc7Var;
        this.Ke = Integer.MAX_VALUE;
        this.Le = Integer.MAX_VALUE;
        this.Me = -1;
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final oxa k3() {
        return oxa.d(1, this, this.Ne.I);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int j1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Hb.x0 && i2 != 0 && this.Ke != Integer.MAX_VALUE && i4 != 0 && this.Le != Integer.MAX_VALUE) {
            int i5 = this.Me;
            int i6 = 0;
            if (getMessageObject() == null) {
                j1 = 0;
            } else {
                j1 = getMessageObject().j1();
            }
            if (i5 == j1) {
                if (!this.Ne.D0) {
                    setTranslationY(-(i2 - this.Ke));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(h63.h).start();
                }
                this.Ke = getTop();
                this.Le = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().j1();
                }
                this.Me = i6;
            }
        }
    }
}
