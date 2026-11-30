package defpackage;
public final class ta4 implements Runnable {
    public final byte a;
    public final String b;
    public final db4 c;

    public ta4(String str, db4 db4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = db4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        db4 db4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                fb4 h = ab4.h(str);
                h.b();
                db4 db4Var2 = h.l;
                if (db4Var2 != null && db4Var2.c == db4Var.c) {
                    h.l = null;
                }
                h.b.add(db4Var);
                h.c();
                if (h.h) {
                    ab4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                fb4 h2 = ab4.h(str);
                h2.b();
                h2.l = db4Var;
                h2.c();
                return;
        }
    }
}
