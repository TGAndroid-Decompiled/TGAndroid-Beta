package defpackage;
public final class pjb implements Comparable {
    public final long a;
    public final byte[] b;

    public pjb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((pjb) obj).a);
    }
}
