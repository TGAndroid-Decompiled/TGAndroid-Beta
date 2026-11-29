package defpackage;
public final class ab4 implements Runnable {
    public final byte a;
    public final String b;
    public final kb4 c;

    public ab4(String str, kb4 kb4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = kb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kb4 kb4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                mb4 h = hb4.h(str);
                h.b();
                kb4 kb4Var2 = h.l;
                if (kb4Var2 != null && kb4Var2.c == kb4Var.c) {
                    h.l = null;
                }
                h.b.add(kb4Var);
                h.c();
                if (h.h) {
                    hb4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                mb4 h2 = hb4.h(str);
                h2.b();
                h2.l = kb4Var;
                h2.c();
                return;
        }
    }
}
