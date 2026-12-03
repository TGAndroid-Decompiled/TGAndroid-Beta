package defpackage;
public abstract class el0 extends xm6 {
    @Override
    public final void e(xm6 xm6Var) {
        if (xm6Var instanceof el0) {
            this.b = xm6Var;
        } else {
            nf6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
