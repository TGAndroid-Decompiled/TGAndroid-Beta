package defpackage;
public final class qn1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final g5a c;
    public final String d;

    public qn1(zv1 zv1Var, g5a g5aVar, String str, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = g5aVar;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        g5a g5aVar = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                g5aVar.dismiss();
                bm.g(str);
                j41.b0(zv1Var).i(wi6.M0(2131745927, null)).j();
                return;
            case 1:
                zv1Var.getClass();
                g5aVar.dismiss();
                bm.g(str);
                j41.b0(zv1Var).i(wi6.M0(2131742673, null)).j();
                return;
            case 2:
                g5aVar.dismiss();
                bm.g("@".concat(str));
                j41.b0(zv1Var).i(wi6.M0(2131743142, null)).j();
                return;
            default:
                g5aVar.dismiss();
                bm.g(str);
                j41.b0(zv1Var).i(wi6.M0(2131752528, null)).j();
                return;
        }
    }
}
