package defpackage;

import android.graphics.RectF;
public final class sw1 implements Runnable {
    public final byte a;
    public final eg2 b;
    public final RectF c;

    public sw1(eg2 eg2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = eg2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                cn.h3(new sw1(eg2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (eg2Var.getScrimBlockBounds() == rectF) {
                    eg2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
