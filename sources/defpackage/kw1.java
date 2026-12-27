package defpackage;

import android.graphics.RectF;
public final class kw1 implements Runnable {
    public final byte a;
    public final wf2 b;
    public final RectF c;

    public kw1(wf2 wf2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = wf2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        wf2 wf2Var = this.b;
        switch (b) {
            case 0:
                an.i3(new kw1(wf2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (wf2Var.getScrimBlockBounds() == rectF) {
                    wf2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
