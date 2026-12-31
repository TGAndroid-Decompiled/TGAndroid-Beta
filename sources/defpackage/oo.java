package defpackage;
public final class oo implements Runnable {
    public final byte a;
    public final xo b;

    public oo(xo xoVar, byte b) {
        this.a = b;
        this.b = xoVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xo xoVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = xoVar.f;
                if (charSequence != null) {
                    xoVar.c(charSequence, xoVar.h, true);
                    xoVar.f = null;
                    xoVar.h = false;
                    return;
                }
                return;
            default:
                xoVar.requestLayout();
                return;
        }
    }
}
