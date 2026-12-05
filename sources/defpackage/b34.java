package defpackage;
public final class b34 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public b34(Object obj, float f, int i, byte b) {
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
                s44 s44Var = ((c34) obj).G;
                try {
                    i96 i96Var = new i96(s44Var.Q.getContext(), 0, f);
                    i96Var.a = i;
                    s44Var.R.v0(i96Var);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                g8a g8aVar = (g8a) obj;
                try {
                    i96 i96Var2 = new i96(g8aVar.i0.getContext(), 0, f);
                    i96Var2.a = i;
                    g8aVar.s0.v0(i96Var2);
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
        }
    }
}
