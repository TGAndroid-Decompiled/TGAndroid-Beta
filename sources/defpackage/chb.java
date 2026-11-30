package defpackage;
public final class chb implements Comparable {
    public final long a;
    public final byte[] b;

    public chb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((chb) obj).a);
    }
}
