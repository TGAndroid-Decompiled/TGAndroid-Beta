package defpackage;
public abstract class hl0 extends yk6 {
    @Override
    public final void e(yk6 yk6Var) {
        if (yk6Var instanceof hl0) {
            this.b = yk6Var;
        } else {
            no5.i("Parent of block must also be block (can not be inline)");
        }
    }
}
