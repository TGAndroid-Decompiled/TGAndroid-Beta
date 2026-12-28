package defpackage;
public final class mo implements Runnable {
    public final byte a;
    public final vo b;

    public mo(vo voVar, byte b) {
        this.a = b;
        this.b = voVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vo voVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = voVar.f;
                if (charSequence != null) {
                    voVar.c(charSequence, voVar.h, true);
                    voVar.f = null;
                    voVar.h = false;
                    return;
                }
                return;
            default:
                voVar.requestLayout();
                return;
        }
    }
}
