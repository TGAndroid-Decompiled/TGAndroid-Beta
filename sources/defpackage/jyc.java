package defpackage;
public final class jyc {
    public final byte a;
    public final byte b;

    public jyc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public jyc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
