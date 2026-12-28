package defpackage;
public final class ch0 {
    public final byte[] a;
    public int b;

    public ch0(int i) {
        this.a = new byte[i];
        this.b = 0;
    }

    public ch0(int i, byte[] bArr) {
        this.a = bArr;
        this.b = i;
    }
}
