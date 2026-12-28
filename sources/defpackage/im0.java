package defpackage;
public abstract class im0 extends wp6 {
    @Override
    public final void e(wp6 wp6Var) {
        if (wp6Var instanceof im0) {
            this.b = wp6Var;
        } else {
            ji6.l("Parent of block must also be block (can not be inline)");
        }
    }
}
