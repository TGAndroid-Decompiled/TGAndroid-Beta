package defpackage;
public final class bu7 implements Runnable {
    public final byte a;
    public final eu7 b;
    public final m3a c;
    public final String d;

    public bu7(eu7 eu7Var, m3a m3aVar, String str, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = m3aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        m3a m3aVar = this.c;
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(eu7Var.a).i(ki6.M0(2131742754, null)).j();
                return;
            case 1:
                eu7Var.getClass();
                m3aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(eu7Var.a).i(ki6.M0(2131743223, null)).j();
                return;
            case 2:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(eu7Var.a).i(ki6.M0(2131752528, null)).j();
                return;
            default:
                m3aVar.dismiss();
                bm.g(str);
                m41.b0(eu7Var.a).i(ki6.M0(2131745977, null)).j();
                return;
        }
    }
}
