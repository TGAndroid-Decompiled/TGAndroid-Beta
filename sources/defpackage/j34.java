package defpackage;
public final class j34 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public j34(Object obj, float f, int i, byte b) {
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
                a54 a54Var = ((k34) obj).G;
                try {
                    ta6 ta6Var = new ta6(a54Var.Q.getContext(), 0, f);
                    ta6Var.a = i;
                    a54Var.R.v0(ta6Var);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                m9a m9aVar = (m9a) obj;
                try {
                    ta6 ta6Var2 = new ta6(m9aVar.i0.getContext(), 0, f);
                    ta6Var2.a = i;
                    m9aVar.s0.v0(ta6Var2);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}
