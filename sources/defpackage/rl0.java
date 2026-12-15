package defpackage;
public abstract class rl0 extends sp6 {
    @Override
    public final void e(sp6 sp6Var) {
        if (sp6Var instanceof rl0) {
            this.b = sp6Var;
        } else {
            hi6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
