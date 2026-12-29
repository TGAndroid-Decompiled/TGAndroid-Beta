package defpackage;
public final class dle implements Runnable {
    public final byte a;
    public final fle b;
    public final ele c;

    public dle(fle fleVar, ele eleVar, byte b) {
        this.a = b;
        this.b = fleVar;
        this.c = eleVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ele eleVar = this.c;
        fle fleVar = this.b;
        switch (b) {
            case 0:
                fleVar.a(eleVar);
                return;
            case 1:
                fleVar.a(eleVar);
                return;
            default:
                fleVar.a(eleVar);
                return;
        }
    }
}
