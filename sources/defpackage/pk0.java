package defpackage;
public final class pk0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final zk0 d;

    public pk0(zk0 zk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = zk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        zk0 zk0Var = this.d;
        switch (b) {
            case 0:
                kl0 kl0Var = zk0Var.p0;
                yrg yrgVar = kl0Var.c;
                yrg yrgVar2 = yrgVar;
                if (yrgVar == null) {
                    ?? obj = new Object();
                    kl0Var.c = obj;
                    yrgVar2 = obj;
                }
                yrgVar2.a(i, charSequence);
                return;
            default:
                zk0Var.U(i, charSequence);
                return;
        }
    }
}
