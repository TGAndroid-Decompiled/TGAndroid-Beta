package defpackage;
public final class uzc {
    public final byte a;
    public final byte b;

    public uzc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public uzc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
