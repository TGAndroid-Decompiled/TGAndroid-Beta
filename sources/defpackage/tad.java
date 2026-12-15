package defpackage;
public final class tad implements Comparable {
    public final int a;
    public final pad b;

    public tad(int i, pad padVar) {
        this.a = i;
        this.b = padVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((tad) obj).a);
    }
}
