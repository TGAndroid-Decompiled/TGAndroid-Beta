package defpackage;
public final class swb extends ew5 {
    public final StringBuilder e;

    public swb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final ew5 s() {
        ew5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
