package defpackage;
public abstract class el0 extends ym6 {
    @Override
    public final void e(ym6 ym6Var) {
        if (ym6Var instanceof el0) {
            this.b = ym6Var;
        } else {
            of6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
