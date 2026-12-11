package defpackage;
public final class n8d implements Comparable {
    public final int a;
    public final j8d b;

    public n8d(int i, j8d j8dVar) {
        this.a = i;
        this.b = j8dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((n8d) obj).a);
    }
}
