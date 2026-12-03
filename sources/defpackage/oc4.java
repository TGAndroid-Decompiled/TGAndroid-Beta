package defpackage;
public final class oc4 implements Runnable {
    public final byte a;
    public final String b;
    public final yc4 c;

    public oc4(String str, yc4 yc4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = yc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yc4 yc4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ad4 h = vc4.h(str);
                h.b();
                yc4 yc4Var2 = h.l;
                if (yc4Var2 != null && yc4Var2.c == yc4Var.c) {
                    h.l = null;
                }
                h.b.add(yc4Var);
                h.c();
                if (h.h) {
                    vc4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                ad4 h2 = vc4.h(str);
                h2.b();
                h2.l = yc4Var;
                h2.c();
                return;
        }
    }
}
