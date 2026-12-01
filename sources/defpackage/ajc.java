package defpackage;
public final class ajc {
    public final byte a;
    public final byte b;

    public ajc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public ajc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
