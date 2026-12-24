package defpackage;
public final class rec extends j76 {
    public final StringBuilder e;

    public rec() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final j76 s() {
        j76.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
