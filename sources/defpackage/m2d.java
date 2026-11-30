package defpackage;
public final class m2d implements Comparable {
    public final int a;
    public final i2d b;

    public m2d(int i, i2d i2dVar) {
        this.a = i;
        this.b = i2dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((m2d) obj).a);
    }
}
