package defpackage;
public final class djc {
    public final byte a;
    public final byte b;

    public djc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public djc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
