package defpackage;
public abstract class ql0 extends vo6 {
    @Override
    public final void e(vo6 vo6Var) {
        if (vo6Var instanceof ql0) {
            this.b = vo6Var;
        } else {
            jh6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
