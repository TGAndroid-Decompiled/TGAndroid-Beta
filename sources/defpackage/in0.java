package defpackage;
public abstract class in0 extends lw6 {
    @Override
    public final void e(lw6 lw6Var) {
        if (lw6Var instanceof in0) {
            this.b = lw6Var;
        } else {
            wo6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
