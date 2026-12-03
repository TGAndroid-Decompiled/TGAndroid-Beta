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
                    w86 w86Var = new w86(r44Var.Q.getContext(), 0, f);
                    w86Var.a = i;
                    r44Var.R.v0(w86Var);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                x6a x6aVar = (x6a) obj;
                try {
                    w86 w86Var2 = new w86(x6aVar.i0.getContext(), 0, f);
                    w86Var2.a = i;
                    x6aVar.s0.v0(w86Var2);
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }
}
