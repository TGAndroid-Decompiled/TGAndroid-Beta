package defpackage;
public final class gob implements Comparable {
    public final long a;
    public final byte[] b;

    public gob(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((gob) obj).a);
    }
}
