package defpackage;
public final class kt7 implements Runnable {
    public final byte a;
    public final nt7 b;
    public final j2a c;
    public final String d;

    public kt7(nt7 nt7Var, j2a j2aVar, String str, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = j2aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        j2a j2aVar = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                j2aVar.dismiss();
                bm.g(str);
                m41.b0(nt7Var.a).i(kh6.M0(2131742785, null)).j();
                return;
            case 1:
                nt7Var.getClass();
                j2aVar.dismiss();
                bm.g("@".concat(str));
                m41.b0(nt7Var.a).i(kh6.M0(2131743253, null)).j();
                return;
            case 2:
                j2aVar.dismiss();
                bm.g(str);
                m41.b0(nt7Var.a).i(kh6.M0(2131752527, null)).j();
                return;
            default:
                j2aVar.dismiss();
                bm.g(str);
                m41.b0(nt7Var.a).i(kh6.M0(2131746001, null)).j();
                return;
        }
    }
}
