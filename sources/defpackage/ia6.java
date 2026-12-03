package defpackage;
public final class ia6 implements Runnable {
    public final byte a;
    public final ja6 b;
    public final na6 c;

    public ia6(ja6 ja6Var, na6 na6Var, byte b) {
        this.a = b;
        this.b = ja6Var;
        this.c = na6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        na6 na6Var = this.c;
        ja6 ja6Var = this.b;
        switch (b) {
            case 0:
                ja6Var.l(na6Var, false);
                return;
            default:
                ja6Var.l(na6Var, false);
                return;
        }
    }
}
