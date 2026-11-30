package defpackage;
public final class ngc {
    public final byte a;
    public final byte b;

    public ngc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public ngc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
