package defpackage;
public abstract class im0 extends rq6 {
    @Override
    public final void e(rq6 rq6Var) {
        if (rq6Var instanceof im0) {
            this.b = rq6Var;
        } else {
            ej6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
