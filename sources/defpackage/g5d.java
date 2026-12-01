package defpackage;
public final class g5d implements Comparable {
    public final int a;
    public final c5d b;

    public g5d(int i, c5d c5dVar) {
        this.a = i;
        this.b = c5dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((g5d) obj).a);
    }
}
