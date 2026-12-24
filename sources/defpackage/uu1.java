package defpackage;

import android.graphics.RectF;
public final class uu1 implements Runnable {
    public final byte a;
    public final yd2 b;
    public final RectF c;

    public uu1(yd2 yd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = yd2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                bm.h3(new uu1(yd2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (yd2Var.getScrimBlockBounds() == rectF) {
                    yd2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
