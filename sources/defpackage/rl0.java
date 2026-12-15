package defpackage;
public abstract class rl0 extends up6 {
    @Override
    public final void e(up6 up6Var) {
        if (up6Var instanceof rl0) {
            this.b = up6Var;
        } else {
            ji6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
