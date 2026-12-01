package defpackage;
public final class g24 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public g24(Object obj, float f, int i, byte b) {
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
                x34 x34Var = ((h24) obj).G;
                try {
                    d86 d86Var = new d86(x34Var.Q.getContext(), 0, f);
                    d86Var.a = i;
                    x34Var.R.v0(d86Var);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            default:
                h6a h6aVar = (h6a) obj;
                try {
                    d86 d86Var2 = new d86(h6aVar.i0.getContext(), 0, f);
                    d86Var2.a = i;
                    h6aVar.s0.v0(d86Var2);
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
        }
    }
}
