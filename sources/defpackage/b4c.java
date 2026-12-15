package defpackage;
public final class b4c extends w06 {
    public final StringBuilder e;

    public b4c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final w06 s() {
        w06.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
