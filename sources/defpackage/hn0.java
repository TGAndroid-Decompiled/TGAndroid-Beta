package defpackage;
public abstract class hn0 extends iw6 {
    @Override
    public final void e(iw6 iw6Var) {
        if (iw6Var instanceof hn0) {
            this.b = iw6Var;
        } else {
            to6.k("Parent of block must also be block (can not be inline)");
        }
    }
}
