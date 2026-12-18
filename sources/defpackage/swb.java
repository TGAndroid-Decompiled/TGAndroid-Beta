package defpackage;
public final class swb implements Comparable {
    public final long a;
    public final byte[] b;

    public swb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((swb) obj).a);
    }
}
