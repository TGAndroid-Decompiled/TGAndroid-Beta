package defpackage;
public abstract class hk0 extends hl6 {
    @Override
    public final void e(hl6 hl6Var) {
        if (hl6Var instanceof hk0) {
            this.b = hl6Var;
        } else {
            wd6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
