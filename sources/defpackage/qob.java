package defpackage;
public final class qob implements Comparable {
    public final long a;
    public final byte[] b;

    public qob(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((qob) obj).a);
    }
}
