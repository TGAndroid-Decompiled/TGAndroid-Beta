package defpackage;
public final class goc {
    public final byte a;
    public final byte b;

    public goc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public goc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
