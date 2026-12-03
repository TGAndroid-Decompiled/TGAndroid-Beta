package defpackage;
public final class pzb extends gy5 {
    public final StringBuilder e;

    public pzb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final gy5 s() {
        gy5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
