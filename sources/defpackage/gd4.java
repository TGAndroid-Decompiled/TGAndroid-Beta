package defpackage;
public final class gd4 implements Runnable {
    public final byte a;
    public final String b;
    public final qd4 c;

    public gd4(String str, qd4 qd4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = qd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd4 qd4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                sd4 h = nd4.h(str);
                h.b();
                qd4 qd4Var2 = h.l;
                if (qd4Var2 != null && qd4Var2.c == qd4Var.c) {
                    h.l = null;
                }
                h.b.add(qd4Var);
                h.c();
                if (h.h) {
                    nd4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                sd4 h2 = nd4.h(str);
                h2.b();
                h2.l = qd4Var;
                h2.c();
                return;
        }
    }
}
