package defpackage;
public final class k15 implements Runnable {
    public final byte a;
    public final d25 b;
    public final yjf c;

    public k15(d25 d25Var, yjf yjfVar, byte b) {
        this.a = b;
        this.b = d25Var;
        this.c = yjfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.c;
        d25 d25Var = this.b;
        switch (b) {
            case 0:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
                d25Var.dismiss();
                return;
            case 1:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
                d25Var.dismiss();
                return;
            default:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
                d25Var.dismiss();
                return;
        }
    }
}
