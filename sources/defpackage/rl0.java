package defpackage;
public abstract class rl0 extends rp6 {
    @Override
    public final void e(rp6 rp6Var) {
        if (rp6Var instanceof rl0) {
            this.b = rp6Var;
        } else {
            gi6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
