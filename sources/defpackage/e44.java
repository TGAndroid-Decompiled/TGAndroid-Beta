package defpackage;
public final class e44 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public e44(Object obj, float f, int i, byte b) {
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
                t54 t54Var = ((f44) obj).J;
                try {
                    vb6 vb6Var = new vb6(t54Var.T.getContext(), 0, f);
                    vb6Var.a = i;
                    t54Var.U.v0(vb6Var);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                v9a v9aVar = (v9a) obj;
                try {
                    vb6 vb6Var2 = new vb6(v9aVar.l0.getContext(), 0, f);
                    vb6Var2.a = i;
                    v9aVar.v0.v0(vb6Var2);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
