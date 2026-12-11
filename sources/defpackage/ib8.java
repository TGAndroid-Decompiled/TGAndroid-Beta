package defpackage;
public final class ib8 extends u8a {
    public final lb8 e;

    public ib8(lb8 lb8Var, hb8 hb8Var) {
        super(hb8Var);
        this.e = lb8Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
