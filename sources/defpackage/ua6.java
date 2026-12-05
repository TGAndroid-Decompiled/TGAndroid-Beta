package defpackage;
public final class ua6 implements Runnable {
    public final byte a;
    public final va6 b;
    public final za6 c;

    public ua6(va6 va6Var, za6 za6Var, byte b) {
        this.a = b;
        this.b = va6Var;
        this.c = za6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        za6 za6Var = this.c;
        va6 va6Var = this.b;
        switch (b) {
            case 0:
                va6Var.l(za6Var, false);
                return;
            default:
                va6Var.l(za6Var, false);
                return;
        }
    }
}
