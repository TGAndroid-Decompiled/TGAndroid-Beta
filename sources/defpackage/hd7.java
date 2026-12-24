package defpackage;
public final class hd7 implements ny2 {
    public final byte a;
    public final lr b;
    public final rn6 c;
    public final w67 d;

    public hd7(lr lrVar, rn6 rn6Var, w67 w67Var, byte b) {
        this.a = b;
        this.b = lrVar;
        this.c = rn6Var;
        this.d = w67Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        w67 w67Var = this.d;
        rn6 rn6Var = this.c;
        lr lrVar = this.b;
        jd7 jd7Var = (jd7) obj;
        switch (b) {
            case 0:
                jd7Var.v(lrVar.b, (fd7) lrVar.c, rn6Var, w67Var);
                return;
            default:
                jd7Var.t(lrVar.b, (fd7) lrVar.c, rn6Var, w67Var);
                return;
        }
    }
}
