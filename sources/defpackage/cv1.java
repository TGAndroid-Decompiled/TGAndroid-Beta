package defpackage;

import android.graphics.RectF;
public final class cv1 implements Runnable {
    public final byte a;
    public final td2 b;
    public final RectF c;

    public cv1(td2 td2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = td2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        td2 td2Var = this.b;
        switch (b) {
            case 0:
                am.g3(new cv1(td2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (td2Var.getScrimBlockBounds() == rectF) {
                    td2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
