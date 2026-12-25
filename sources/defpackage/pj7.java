package defpackage;

import android.content.Context;
public final class pj7 extends dg2 {
    public int Ke;
    public int Le;
    public int Me;
    public final qj7 Ne;

    public pj7(qj7 qj7Var, Context context, int i, z6c z6cVar) {
        super(context, i, true, null, z6cVar);
        this.Ne = qj7Var;
        this.Ke = Integer.MAX_VALUE;
        this.Le = Integer.MAX_VALUE;
        this.Me = -1;
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final y7b j3() {
        return y7b.d(1, this, this.Ne.I);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i1;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Hb.x0 && i2 != 0 && this.Ke != Integer.MAX_VALUE && i4 != 0 && this.Le != Integer.MAX_VALUE) {
            int i5 = this.Me;
            int i6 = 0;
            if (getMessageObject() == null) {
                i1 = 0;
            } else {
                i1 = getMessageObject().i1();
            }
            if (i5 == i1) {
                if (!this.Ne.D0) {
                    setTranslationY(-(i2 - this.Ke));
                    animate().translationY(0.0f).setDuration(320L).setInterpolator(k93.h).start();
                }
                this.Ke = getTop();
                this.Le = getBottom();
                if (getMessageObject() != null) {
                    i6 = getMessageObject().i1();
                }
                this.Me = i6;
            }
        }
    }
}
