package defpackage;

import android.graphics.RectF;
public final class ju1 implements Runnable {
    public final byte a;
    public final yc2 b;
    public final RectF c;

    public ju1(yc2 yc2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = yc2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        yc2 yc2Var = this.b;
        switch (b) {
            case 0:
                gl.e3(new ju1(yc2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (yc2Var.getScrimBlockBounds() == rectF) {
                    yc2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
