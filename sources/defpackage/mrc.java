package defpackage;
public final class mrc {
    public final byte a;
    public final byte b;

    public mrc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public mrc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
