package defpackage;
public final class f16 implements Runnable {
    public final byte a;
    public final i16 b;

    public f16(i16 i16Var, byte b) {
        this.a = b;
        this.b = i16Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i16 i16Var = this.b;
        switch (b) {
            case 0:
                v21 v21Var = i16Var.A;
                if (v21Var != null) {
                    i16Var.a.g(v21Var);
                    i16Var.A = null;
                    return;
                }
                return;
            default:
                i16Var.a(null, true, null);
                return;
        }
    }
}
