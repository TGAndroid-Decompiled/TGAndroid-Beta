package defpackage;
public final class hdc extends g76 {
    public final StringBuilder e;

    public hdc() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final g76 s() {
        g76.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
