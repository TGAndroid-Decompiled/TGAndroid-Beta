package defpackage;
public final class tlc {
    public final byte a;
    public final byte b;

    public tlc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public tlc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
