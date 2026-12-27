package defpackage;
public final class uxd extends b76 {
    public final StringBuilder e;

    public uxd() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final b76 s() {
        b76.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
