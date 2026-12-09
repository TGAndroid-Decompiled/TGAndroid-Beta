package defpackage;
public final class hd4 implements Runnable {
    public final byte a;
    public final String b;
    public final rd4 c;

    public hd4(String str, rd4 rd4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = rd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rd4 rd4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                td4 h = od4.h(str);
                h.b();
                rd4 rd4Var2 = h.l;
                if (rd4Var2 != null && rd4Var2.c == rd4Var.c) {
                    h.l = null;
                }
                h.b.add(rd4Var);
                h.c();
                if (h.h) {
                    od4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                return;
            default:
                td4 h2 = od4.h(str);
                h2.b();
                h2.l = rd4Var;
                h2.c();
                return;
        }
    }
}
