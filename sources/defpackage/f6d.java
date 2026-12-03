package defpackage;
public final class f6d implements Comparable {
    public final int a;
    public final b6d b;

    public f6d(int i, b6d b6dVar) {
        this.a = i;
        this.b = b6dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((f6d) obj).a);
    }
}
