package defpackage;
public class b3c {
    public final String c;
    public int d;
    public final c3c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public b3c(c3c c3cVar, String str) {
        this.e = c3cVar;
        this.c = str;
        c3cVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = g37.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
