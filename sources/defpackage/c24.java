package defpackage;
public final class c24 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public c24(Object obj, float f, int i, byte b) {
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
                t34 t34Var = ((d24) obj).G;
                try {
                    x66 x66Var = new x66(t34Var.Q.getContext(), 0, f);
                    x66Var.a = i;
                    t34Var.R.v0(x66Var);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                g4a g4aVar = (g4a) obj;
                try {
                    x66 x66Var2 = new x66(g4aVar.i0.getContext(), 0, f);
                    x66Var2.a = i;
                    g4aVar.s0.v0(x66Var2);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }
}
