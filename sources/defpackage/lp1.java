package defpackage;
public final class lp1 implements Runnable {
    public final byte a = 0;
    public final wu1 b;
    public final mkb c;
    public final jxb d;
    public final s8d e;

    public lp1(wu1 wu1Var, mkb mkbVar, jxb jxbVar, s8d s8dVar) {
        this.b = wu1Var;
        this.c = mkbVar;
        this.d = jxbVar;
        this.e = s8dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s8d s8dVar = this.e;
        jxb jxbVar = this.d;
        mkb mkbVar = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.v9(mkbVar, jxbVar, s8dVar);
                return;
            default:
                wu1Var.t9(mkbVar, jxbVar, s8dVar);
                return;
        }
    }

    public lp1(wu1 wu1Var, jxb jxbVar, mkb mkbVar, s8d s8dVar) {
        this.b = wu1Var;
        this.d = jxbVar;
        this.c = mkbVar;
        this.e = s8dVar;
    }
}
