package defpackage;
public final class vj0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final fk0 d;

    public vj0(fk0 fk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = fk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        fk0 fk0Var = this.d;
        switch (b) {
            case 0:
                qk0 qk0Var = fk0Var.m0;
                q1e q1eVar = qk0Var.c;
                q1e q1eVar2 = q1eVar;
                if (q1eVar == null) {
                    ?? obj = new Object();
                    qk0Var.c = obj;
                    q1eVar2 = obj;
                }
                q1eVar2.a(i, charSequence);
                return;
            default:
                fk0Var.U(i, charSequence);
                return;
        }
    }
}
