package defpackage;
public abstract class hm0 extends bv6 {
    @Override
    public final void e(bv6 bv6Var) {
        if (bv6Var instanceof hm0) {
            this.b = bv6Var;
        } else {
            nn6.k("Parent of block must also be block (can not be inline)");
        }
    }
}
