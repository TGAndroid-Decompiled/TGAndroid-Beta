package defpackage;
public final class syb extends kx5 {
    public final StringBuilder e;

    public syb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final kx5 s() {
        kx5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
