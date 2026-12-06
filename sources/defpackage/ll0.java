package defpackage;
public abstract class ll0 extends pn6 {
    @Override
    public final void e(pn6 pn6Var) {
        if (pn6Var instanceof ll0) {
            this.b = pn6Var;
        } else {
            eg6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
