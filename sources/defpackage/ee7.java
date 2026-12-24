package defpackage;

import android.content.Context;
public final class ee7 extends yd2 {
    public int Ae;
    public int Be;
    public final fe7 Ce;
    public int ze;

    public ee7(fe7 fe7Var, Context context, int i, k0c k0cVar) {
        super(context, i, true, null, k0cVar);
        this.Ce = fe7Var;
        this.ze = Integer.MAX_VALUE;
        this.Ae = Integer.MAX_VALUE;
        this.Be = -1;
    }

    @Override
    public final c1b i3() {
        return c1b.d(1, this, this.Ce.F);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Ab.x0 && i2 != 0 && this.ze != Integer.MAX_VALUE && i4 != 0 && this.Ae != Integer.MAX_VALUE) {
            int i5 = this.Be;
            int i6 = 0;
            if (getMessageObject() == null) {
                i1 = 0;
            } else {
                i1 = getMessageObject().i1();
            }
            if (i5 == i1) {
                if (!this.Ce.A0) {
                    setTranslationY(-(i2 - this.ze));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(a73.h).start();
                }
                this.ze = getTop();
                this.Ae = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().i1();
                }
                this.Be = i6;
            }
        }
    }
}
