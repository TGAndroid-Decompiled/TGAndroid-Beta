package defpackage;
public abstract class en0 extends ew6 {
    @Override
    public final void e(ew6 ew6Var) {
        if (ew6Var instanceof en0) {
            this.b = ew6Var;
        } else {
            po6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
