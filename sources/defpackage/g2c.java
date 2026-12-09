package defpackage;
public final class g2c extends zz5 {
    public final StringBuilder e;

    public g2c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final zz5 s() {
        zz5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
