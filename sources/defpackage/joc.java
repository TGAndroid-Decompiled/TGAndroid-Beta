package defpackage;
public final class joc {
    public final byte a;
    public final byte b;

    public joc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public joc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
