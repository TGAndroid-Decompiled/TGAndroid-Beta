package defpackage;
public final class k9f {
    public final byte a;
    public final byte b;

    public k9f(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public k9f(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
