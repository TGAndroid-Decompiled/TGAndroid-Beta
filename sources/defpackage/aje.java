package defpackage;
public final class aje {
    public final byte a;
    public final byte b;

    public aje(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public aje(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
