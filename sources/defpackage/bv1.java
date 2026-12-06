package defpackage;

import android.graphics.RectF;
public final class bv1 implements Runnable {
    public final byte a;
    public final qd2 b;
    public final RectF c;

    public bv1(qd2 qd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = qd2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        qd2 qd2Var = this.b;
        switch (b) {
            case 0:
                ul.f3(new bv1(qd2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (qd2Var.getScrimBlockBounds() == rectF) {
                    qd2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
