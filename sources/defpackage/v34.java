package defpackage;
public final class v34 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public v34(Object obj, float f, int i, byte b) {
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
                m54 m54Var = ((w34) obj).G;
                try {
                    nb6 nb6Var = new nb6(m54Var.Q.getContext(), 0, f);
                    nb6Var.a = i;
                    m54Var.R.v0(nb6Var);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                jaa jaaVar = (jaa) obj;
                try {
                    nb6 nb6Var2 = new nb6(jaaVar.i0.getContext(), 0, f);
                    nb6Var2.a = i;
                    jaaVar.s0.v0(nb6Var2);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
