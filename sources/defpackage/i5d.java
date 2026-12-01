package defpackage;
public final class i5d implements Comparable {
    public final int a;
    public final e5d b;

    public i5d(int i, e5d e5dVar) {
        this.a = i;
        this.b = e5dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((i5d) obj).a);
    }
}
