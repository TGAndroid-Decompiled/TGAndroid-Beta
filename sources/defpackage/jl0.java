package defpackage;
public final class jl0 implements Runnable {
    public final byte a;
    public final int b;
    public final CharSequence c;
    public final tl0 d;

    public jl0(tl0 tl0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = tl0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        tl0 tl0Var = this.d;
        switch (b) {
            case 0:
                em0 em0Var = tl0Var.p0;
                v0g v0gVar = em0Var.c;
                v0g v0gVar2 = v0gVar;
                if (v0gVar == null) {
                    ?? obj = new Object();
                    em0Var.c = obj;
                    v0gVar2 = obj;
                }
                v0gVar2.a(i, charSequence);
                return;
            default:
                tl0Var.U(i, charSequence);
                return;
        }
    }
}
