package defpackage;
public final class s0f extends zx5 {
    public final StringBuilder e;

    public s0f() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final zx5 s() {
        zx5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
