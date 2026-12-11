package defpackage;
public abstract class rl0 extends uo6 {
    @Override
    public final void e(uo6 uo6Var) {
        if (uo6Var instanceof rl0) {
            this.b = uo6Var;
        } else {
            ih6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
