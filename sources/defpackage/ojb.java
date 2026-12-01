package defpackage;
public final class ojb implements Comparable {
    public final long a;
    public final byte[] b;

    public ojb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((ojb) obj).a);
    }
}
