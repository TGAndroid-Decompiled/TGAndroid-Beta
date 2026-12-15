package defpackage;
public final class sob implements Comparable {
    public final long a;
    public final byte[] b;

    public sob(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((sob) obj).a);
    }
}
