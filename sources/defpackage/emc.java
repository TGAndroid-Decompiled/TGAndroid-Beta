package defpackage;
public final class emc {
    public final byte a;
    public final byte b;

    public emc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public emc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
