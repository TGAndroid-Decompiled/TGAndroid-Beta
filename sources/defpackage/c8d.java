package defpackage;
public final class c8d implements Comparable {
    public final int a;
    public final y7d b;

    public c8d(int i, y7d y7dVar) {
        this.a = i;
        this.b = y7dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((c8d) obj).a);
    }
}
