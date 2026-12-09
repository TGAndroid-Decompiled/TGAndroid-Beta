package defpackage;
public final class ak0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final kk0 d;

    public ak0(kk0 kk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = kk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        kk0 kk0Var = this.d;
        switch (b) {
            case 0:
                vk0 vk0Var = kk0Var.m0;
                j2e j2eVar = vk0Var.c;
                j2e j2eVar2 = j2eVar;
                if (j2eVar == null) {
                    ?? obj = new Object();
                    vk0Var.c = obj;
                    j2eVar2 = obj;
                }
                j2eVar2.a(i, charSequence);
                return;
            default:
                kk0Var.U(i, charSequence);
                return;
        }
    }
}
