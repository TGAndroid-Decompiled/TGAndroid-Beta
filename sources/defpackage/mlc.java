package defpackage;
public final class mlc {
    public final byte a;
    public final byte b;

    public mlc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public mlc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
