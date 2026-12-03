package defpackage;
public final class pzb extends ey5 {
    public final StringBuilder e;

    public pzb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final ey5 s() {
        ey5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
