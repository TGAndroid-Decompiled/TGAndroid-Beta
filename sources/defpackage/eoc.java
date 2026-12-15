package defpackage;
public final class eoc {
    public final byte a;
    public final byte b;

    public eoc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public eoc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
