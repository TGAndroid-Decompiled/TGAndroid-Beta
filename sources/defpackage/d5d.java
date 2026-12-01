package defpackage;
public final class d5d implements Comparable {
    public final int a;
    public final z4d b;

    public d5d(int i, z4d z4dVar) {
        this.a = i;
        this.b = z4dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((d5d) obj).a);
    }
}
