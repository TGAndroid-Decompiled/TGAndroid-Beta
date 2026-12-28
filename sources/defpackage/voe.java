package defpackage;
public final class voe extends j16 {
    public final StringBuilder e;

    public voe() {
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
