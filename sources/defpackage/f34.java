package defpackage;
public final class f34 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public f34(Object obj, float f, int i, byte b) {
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
                w44 w44Var = ((g34) obj).G;
                try {
                    n96 n96Var = new n96(w44Var.Q.getContext(), 0, f);
                    n96Var.a = i;
                    w44Var.R.v0(n96Var);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                r8a r8aVar = (r8a) obj;
                try {
                    n96 n96Var2 = new n96(r8aVar.i0.getContext(), 0, f);
                    n96Var2.a = i;
                    r8aVar.s0.v0(n96Var2);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }
}
