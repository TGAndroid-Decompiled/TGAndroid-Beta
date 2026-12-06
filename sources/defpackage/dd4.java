package defpackage;
public final class dd4 implements Runnable {
    public final byte a;
    public final String b;
    public final nd4 c;

    public dd4(String str, nd4 nd4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = nd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nd4 nd4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                pd4 h = kd4.h(str);
                h.b();
                nd4 nd4Var2 = h.l;
                if (nd4Var2 != null && nd4Var2.c == nd4Var.c) {
                    h.l = null;
                }
                h.b.add(nd4Var);
                h.c();
                if (h.h) {
                    kd4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                pd4 h2 = kd4.h(str);
                h2.b();
                h2.l = nd4Var;
                h2.c();
                return;
        }
    }
}
