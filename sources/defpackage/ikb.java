package defpackage;
public final class ikb implements Comparable {
    public final long a;
    public final byte[] b;

    public ikb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((ikb) obj).a);
    }
}
