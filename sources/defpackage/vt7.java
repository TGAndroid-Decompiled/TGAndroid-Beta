package defpackage;
public final class vt7 implements Runnable {
    public final byte a;
    public final yt7 b;
    public final g3a c;
    public final String d;

    public vt7(yt7 yt7Var, g3a g3aVar, String str, byte b) {
        this.a = b;
        this.b = yt7Var;
        this.c = g3aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        g3a g3aVar = this.c;
        yt7 yt7Var = this.b;
        switch (b) {
            case 0:
                g3aVar.dismiss();
                bm.g(str);
                m41.b0(yt7Var.a).i(fi6.M0(2131742754, null)).j();
                return;
            case 1:
                yt7Var.getClass();
                g3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(yt7Var.a).i(fi6.M0(2131743223, null)).j();
                return;
            case 2:
                g3aVar.dismiss();
                bm.g(str);
                m41.b0(yt7Var.a).i(fi6.M0(2131752528, null)).j();
                return;
            default:
                g3aVar.dismiss();
                bm.g(str);
                m41.b0(yt7Var.a).i(fi6.M0(2131745977, null)).j();
                return;
        }
    }
}
