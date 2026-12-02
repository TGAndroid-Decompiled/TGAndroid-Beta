package defpackage;
public final class a34 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public a34(Object obj, float f, int i, byte b) {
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
                r44 r44Var = ((b34) obj).G;
                try {
                    x86 x86Var = new x86(r44Var.Q.getContext(), 0, f);
                    x86Var.a = i;
                    r44Var.R.v0(x86Var);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                y6a y6aVar = (y6a) obj;
                try {
                    x86 x86Var2 = new x86(y6aVar.i0.getContext(), 0, f);
                    x86Var2.a = i;
                    y6aVar.s0.v0(x86Var2);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
