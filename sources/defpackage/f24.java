package defpackage;
public final class f24 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public f24(Object obj, float f, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                w34 w34Var = ((g24) obj).G;
                try {
                    c86 c86Var = new c86(w34Var.Q.getContext(), 0, f);
                    c86Var.a = i;
                    w34Var.R.v0(c86Var);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                i6a i6aVar = (i6a) obj;
                try {
                    c86 c86Var2 = new c86(i6aVar.i0.getContext(), 0, f);
                    c86Var2.a = i;
                    i6aVar.s0.v0(c86Var2);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}
