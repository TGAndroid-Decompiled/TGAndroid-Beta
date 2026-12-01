package defpackage;
public abstract class sk0 extends fm6 {
    @Override
    public final void e(fm6 fm6Var) {
        if (fm6Var instanceof sk0) {
            this.b = fm6Var;
        } else {
            ue6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
