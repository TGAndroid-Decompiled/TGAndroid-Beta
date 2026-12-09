package defpackage;
public final class nw0 implements glc {
    public final byte a;
    public final jw3 b;

    public nw0(jw3 jw3Var, byte b) {
        this.a = b;
        this.b = jw3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jw3 jw3Var = this.b;
        switch (b) {
            case 0:
                bm.w1(jw3Var);
                bm.g3((Runnable) obj, 80L);
                return;
            default:
                jw3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
