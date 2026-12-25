package defpackage;
public final class oxb implements Comparable {
    public final long a;
    public final byte[] b;

    public oxb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((oxb) obj).a);
    }
}
