package defpackage;
public final class iad implements Comparable {
    public final int a;
    public final ead b;

    public iad(int i, ead eadVar) {
        this.a = i;
        this.b = eadVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((iad) obj).a);
    }
}
