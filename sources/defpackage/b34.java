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
                    y86 y86Var = new y86(s44Var.Q.getContext(), 0, f);
                    y86Var.a = i;
                    s44Var.R.v0(y86Var);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                y6a y6aVar = (y6a) obj;
                try {
                    y86 y86Var2 = new y86(y6aVar.i0.getContext(), 0, f);
                    y86Var2.a = i;
                    y6aVar.s0.v0(y86Var2);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
