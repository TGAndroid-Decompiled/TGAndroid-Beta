package defpackage;
public final class nze implements b66, a66 {
    public final i0f a;
    public final xa7 b;
    public final o31 c;
    public final vq2 d;

    public nze(i0f i0fVar, xa7 xa7Var, o31 o31Var, vq2 vq2Var) {
        this.a = i0fVar;
        this.b = xa7Var;
        this.c = o31Var;
        this.d = vq2Var;
    }

    @Override
    public final void a(String str) {
        nm.h3(new n4b(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override
    public final void o(Exception exc) {
        nm.h3(new k0b(this.a, this.b, this.c, this.d, (byte) 18));
    }
}
