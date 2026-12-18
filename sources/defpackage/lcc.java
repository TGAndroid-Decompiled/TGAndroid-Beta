package defpackage;
public final class lcc extends b66 {
    public final StringBuilder e;

    public lcc() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final b66 s() {
        b66.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
