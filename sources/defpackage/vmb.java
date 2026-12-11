package defpackage;
public final class vmb implements Comparable {
    public final long a;
    public final byte[] b;

    public vmb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((vmb) obj).a);
    }
}
