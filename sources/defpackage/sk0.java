package defpackage;
public abstract class sk0 extends em6 {
    @Override
    public final void e(em6 em6Var) {
        if (em6Var instanceof sk0) {
            this.b = em6Var;
        } else {
            te6.j("Parent of block must also be block (can not be inline)");
        }
    }
}
