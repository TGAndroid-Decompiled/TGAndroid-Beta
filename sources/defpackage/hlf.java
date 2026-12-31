package defpackage;
public final class hlf {
    public final byte a;
    public final byte b;

    public hlf(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public hlf(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
