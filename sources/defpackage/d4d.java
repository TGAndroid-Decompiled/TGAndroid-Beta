package defpackage;
public final class d4d implements Comparable {
    public final int a;
    public final z3d b;

    public d4d(int i, z3d z3dVar) {
        this.a = i;
        this.b = z3dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((d4d) obj).a);
    }
}
