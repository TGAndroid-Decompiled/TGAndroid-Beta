package defpackage;
public final class edf {
    public final byte a;
    public final byte b;

    public edf(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public edf(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
