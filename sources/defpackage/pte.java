package defpackage;
public final class pte implements Runnable {
    public final byte a;
    public final ute b;
    public final int c;

    public pte(ute uteVar, int i, byte b) {
        this.a = b;
        this.b = uteVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ute uteVar = this.b;
        switch (b) {
            case 0:
                an.h3(new pte(uteVar, i, (byte) 2));
                return;
            case 1:
                an.h3(new pte(uteVar, i, (byte) 3));
                return;
            case 2:
                uteVar.c(i);
                return;
            default:
                uteVar.a(i);
                return;
        }
    }
}
