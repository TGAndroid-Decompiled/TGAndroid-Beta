package defpackage;
public abstract class cm0 extends an6 {
    @Override
    public final void e(an6 an6Var) {
        if (an6Var instanceof cm0) {
            this.b = an6Var;
        } else {
            qf6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
