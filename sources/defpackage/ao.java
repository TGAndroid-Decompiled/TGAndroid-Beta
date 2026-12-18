package defpackage;
public final class ao implements Runnable {
    public final byte a;
    public final ko b;

    public ao(ko koVar, byte b) {
        this.a = b;
        this.b = koVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ko koVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = koVar.f;
                if (charSequence != null) {
                    koVar.c(charSequence, koVar.h, true);
                    koVar.f = null;
                    koVar.h = false;
                    return;
                }
                return;
            default:
                koVar.requestLayout();
                return;
        }
    }
}
