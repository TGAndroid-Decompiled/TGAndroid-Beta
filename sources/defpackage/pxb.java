package defpackage;
public final class pxb extends mw5 {
    public final StringBuilder e;

    public pxb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final mw5 s() {
        mw5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
