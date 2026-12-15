package defpackage;
public final class nob implements Comparable {
    public final long a;
    public final byte[] b;

    public nob(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((nob) obj).a);
    }
}
