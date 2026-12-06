package defpackage;
public class j0c {
    public final String c;
    public int d;
    public final k0c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public j0c(k0c k0cVar, String str) {
        this.e = k0cVar;
        this.c = str;
        k0cVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = ez6.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
