package defpackage;
public final class a2c extends xz5 {
    public final StringBuilder e;

    public a2c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final xz5 s() {
        xz5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
