package defpackage;
public final class s64 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public s64(Object obj, float f, int i, byte b) {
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
                i84 i84Var = ((t64) obj).J;
                try {
                    wg6 wg6Var = new wg6(i84Var.T.getContext(), 0, f);
                    wg6Var.a = i;
                    i84Var.U.v0(wg6Var);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                iia iiaVar = (iia) obj;
                try {
                    wg6 wg6Var2 = new wg6(iiaVar.l0.getContext(), 0, f);
                    wg6Var2.a = i;
                    iiaVar.v0.v0(wg6Var2);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}
