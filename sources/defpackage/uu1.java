package defpackage;

import android.graphics.RectF;
public final class uu1 implements Runnable {
    public final byte a;
    public final bd2 b;
    public final RectF c;

    public uu1(bd2 bd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = bd2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        bd2 bd2Var = this.b;
        switch (b) {
            case 0:
                hm.d3(new uu1(bd2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (bd2Var.getScrimBlockBounds() == rectF) {
                    bd2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
