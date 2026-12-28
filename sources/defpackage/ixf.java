package defpackage;
public final class ixf implements Comparable {
    public final int a;
    public final exf b;

    public ixf(int i, exf exfVar) {
        this.a = i;
        this.b = exfVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((ixf) obj).a);
    }
}
