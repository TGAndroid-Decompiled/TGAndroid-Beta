package defpackage;
public final class f1c extends qy5 {
    public final StringBuilder e;

    public f1c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final qy5 s() {
        qy5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
