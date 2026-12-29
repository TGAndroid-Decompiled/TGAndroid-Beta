package defpackage;
public final class f44 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public f44(Object obj, float f, int i, byte b) {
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
                u54 u54Var = ((g44) obj).J;
                try {
                    zb6 zb6Var = new zb6(u54Var.T.getContext(), 0, f);
                    zb6Var.a = i;
                    u54Var.U.v0(zb6Var);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                qba qbaVar = (qba) obj;
                try {
                    zb6 zb6Var2 = new zb6(qbaVar.l0.getContext(), 0, f);
                    zb6Var2.a = i;
                    qbaVar.v0.v0(zb6Var2);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
