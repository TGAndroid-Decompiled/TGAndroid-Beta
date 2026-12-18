package defpackage;
public final class kh4 implements Runnable {
    public final byte a;
    public final String b;
    public final th4 c;

    public kh4(String str, th4 th4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = th4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        th4 th4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                vh4 h = qh4.h(str);
                h.b();
                th4 th4Var2 = h.l;
                if (th4Var2 != null && th4Var2.c == th4Var.c) {
                    h.l = null;
                }
                h.b.add(th4Var);
                h.c();
                if (h.h) {
                    qh4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                vh4 h2 = qh4.h(str);
                h2.b();
                h2.l = th4Var;
                h2.c();
                return;
        }
    }
}
