package defpackage;
public abstract class fl0 extends zm6 {
    @Override
    public final void e(zm6 zm6Var) {
        if (zm6Var instanceof fl0) {
            this.b = zm6Var;
        } else {
            pf6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
