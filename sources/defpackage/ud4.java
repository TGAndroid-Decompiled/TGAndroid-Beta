package defpackage;
public final class ud4 implements Runnable {
    public final byte a;
    public final String b;
    public final ee4 c;

    public ud4(String str, ee4 ee4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = ee4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee4 ee4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ge4 h = be4.h(str);
                h.b();
                ee4 ee4Var2 = h.l;
                if (ee4Var2 != null && ee4Var2.c == ee4Var.c) {
                    h.l = null;
                }
                h.b.add(ee4Var);
                h.c();
                if (h.h) {
                    be4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                ge4 h2 = be4.h(str);
                h2.b();
                h2.l = ee4Var;
                h2.c();
                return;
        }
    }
}
