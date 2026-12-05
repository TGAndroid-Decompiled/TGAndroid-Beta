package defpackage;
public final class v7d implements Comparable {
    public final int a;
    public final r7d b;

    public v7d(int i, r7d r7dVar) {
        this.a = i;
        this.b = r7dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((v7d) obj).a);
    }
}
