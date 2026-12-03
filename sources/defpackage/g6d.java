package defpackage;
public final class g6d implements Comparable {
    public final int a;
    public final c6d b;

    public g6d(int i, c6d c6dVar) {
        this.a = i;
        this.b = c6dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((g6d) obj).a);
    }
}
