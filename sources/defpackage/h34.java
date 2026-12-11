package defpackage;
public final class h34 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public h34(Object obj, float f, int i, byte b) {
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
                y44 y44Var = ((i34) obj).G;
                try {
                    ra6 ra6Var = new ra6(y44Var.Q.getContext(), 0, f);
                    ra6Var.a = i;
                    y44Var.R.v0(ra6Var);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                e9a e9aVar = (e9a) obj;
                try {
                    ra6 ra6Var2 = new ra6(e9aVar.i0.getContext(), 0, f);
                    ra6Var2.a = i;
                    e9aVar.s0.v0(ra6Var2);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }
}
