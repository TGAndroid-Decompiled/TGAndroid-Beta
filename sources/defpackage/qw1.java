package defpackage;

import android.graphics.RectF;
public final class qw1 implements Runnable {
    public final byte a;
    public final dg2 b;
    public final RectF c;

    public qw1(dg2 dg2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = dg2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        dg2 dg2Var = this.b;
        switch (b) {
            case 0:
                cn.h3(new qw1(dg2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (dg2Var.getScrimBlockBounds() == rectF) {
                    dg2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
