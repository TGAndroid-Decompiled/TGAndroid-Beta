package defpackage;
public final class qzb extends fy5 {
    public final StringBuilder e;

    public qzb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final fy5 s() {
        fy5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
