package defpackage;

import android.graphics.RectF;
public final class fv1 implements Runnable {
    public final byte a;
    public final vd2 b;
    public final RectF c;

    public fv1(vd2 vd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = vd2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        vd2 vd2Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new fv1(vd2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (vd2Var.getScrimBlockBounds() == rectF) {
                    vd2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
