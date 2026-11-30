package defpackage;
public final class iwb extends jv5 {
    public final StringBuilder e;

    public iwb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final jv5 s() {
        jv5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
