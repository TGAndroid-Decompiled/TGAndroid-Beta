package defpackage;
public final class m1c extends vy5 {
    public final StringBuilder e;

    public m1c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final vy5 s() {
        vy5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
