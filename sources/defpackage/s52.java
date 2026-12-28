package defpackage;
public final class s52 implements Runnable {
    public final byte a;
    public final a62 b;
    public final kq5 c;

    public s52(a62 a62Var, kq5 kq5Var, byte b) {
        this.a = b;
        this.b = a62Var;
        this.c = kq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kq5 kq5Var = this.c;
        a62 a62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((un2) kq5Var).z();
                } catch (Exception unused) {
                }
                nm.h3(new s52(a62Var, kq5Var, (byte) 1));
                return;
            default:
                a62Var.j0(kq5Var);
                return;
        }
    }
}
