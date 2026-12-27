package defpackage;
public final class nyb implements Comparable {
    public final long a;
    public final byte[] b;

    public nyb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((nyb) obj).a);
    }
}
