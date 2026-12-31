package defpackage;
public final class k24 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public k24(Object obj, float f, int i, byte b) {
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
                w34 w34Var = ((l24) obj).J;
                try {
                    n86 n86Var = new n86(w34Var.T.getContext(), 0, f);
                    n86Var.a = i;
                    w34Var.U.v0(n86Var);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                q5a q5aVar = (q5a) obj;
                try {
                    n86 n86Var2 = new n86(q5aVar.l0.getContext(), 0, f);
                    n86Var2.a = i;
                    q5aVar.v0.v0(n86Var2);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
