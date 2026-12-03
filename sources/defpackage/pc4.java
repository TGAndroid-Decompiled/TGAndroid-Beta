package defpackage;
public final class pc4 implements Runnable {
    public final byte a;
    public final String b;
    public final zc4 c;

    public pc4(String str, zc4 zc4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = zc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zc4 zc4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                bd4 h = wc4.h(str);
                h.b();
                zc4 zc4Var2 = h.l;
                if (zc4Var2 != null && zc4Var2.c == zc4Var.c) {
                    h.l = null;
                }
                h.b.add(zc4Var);
                h.c();
                if (h.h) {
                    wc4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                bd4 h2 = wc4.h(str);
                h2.b();
                h2.l = zc4Var;
                h2.c();
                return;
        }
    }
}
