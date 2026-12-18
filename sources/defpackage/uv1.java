package defpackage;

import android.graphics.RectF;
public final class uv1 implements Runnable {
    public final byte a;
    public final bf2 b;
    public final RectF c;

    public uv1(bf2 bf2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = bf2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        bf2 bf2Var = this.b;
        switch (b) {
            case 0:
                cm.g3(new uv1(bf2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (bf2Var.getScrimBlockBounds() == rectF) {
                    bf2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
