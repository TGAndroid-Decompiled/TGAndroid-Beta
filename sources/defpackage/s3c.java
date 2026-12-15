package defpackage;
public final class s3c extends t06 {
    public final StringBuilder e;

    public s3c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final t06 s() {
        t06.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
