package defpackage;
public final class ixc {
    public final byte a;
    public final byte b;

    public ixc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public ixc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
