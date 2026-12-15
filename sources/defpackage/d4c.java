package defpackage;
public final class d4c extends y06 {
    public final StringBuilder e;

    public d4c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final y06 s() {
        y06.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
