package defpackage;

import android.graphics.RectF;
public final class vu1 implements Runnable {
    public final byte a;
    public final od2 b;
    public final RectF c;

    public vu1(od2 od2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = od2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        od2 od2Var = this.b;
        switch (b) {
            case 0:
                nm.i3(new vu1(od2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (od2Var.getScrimBlockBounds() == rectF) {
                    od2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
