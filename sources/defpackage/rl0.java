package defpackage;
public abstract class rl0 extends pp6 {
    @Override
    public final void e(pp6 pp6Var) {
        if (pp6Var instanceof rl0) {
            this.b = pp6Var;
        } else {
            ei6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
