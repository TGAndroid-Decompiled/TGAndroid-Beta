package defpackage;
public final class bp implements Runnable {
    public final byte a;
    public final kp b;

    public bp(kp kpVar, byte b) {
        this.a = b;
        this.b = kpVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kp kpVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = kpVar.f;
                if (charSequence != null) {
                    kpVar.c(charSequence, kpVar.h, true);
                    kpVar.f = null;
                    kpVar.h = false;
                    return;
                }
                return;
            default:
                kpVar.requestLayout();
                return;
        }
    }
}
