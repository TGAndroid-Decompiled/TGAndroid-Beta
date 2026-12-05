package defpackage;
public class c0c {
    public final String c;
    public int d;
    public final d0c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public c0c(d0c d0cVar, String str) {
        this.e = d0cVar;
        this.c = str;
        d0cVar.a++;
    }

    public String toString() {
        String q;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            q = "not done";
        } else {
            q = wx6.q(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(q);
        return sb.toString();
    }
}
