package defpackage;
public final class dmb implements Comparable {
    public final long a;
    public final byte[] b;

    public dmb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((dmb) obj).a);
    }
}
