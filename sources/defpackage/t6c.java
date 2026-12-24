package defpackage;
public final class t6c extends j16 {
    public final StringBuilder e;

    public t6c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final j16 s() {
        j16.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
