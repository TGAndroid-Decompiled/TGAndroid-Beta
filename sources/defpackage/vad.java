package defpackage;
public final class vad implements Comparable {
    public final int a;
    public final rad b;

    public vad(int i, rad radVar) {
        this.a = i;
        this.b = radVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((vad) obj).a);
    }
}
