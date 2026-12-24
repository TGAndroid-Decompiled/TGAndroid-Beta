package defpackage;
public class r5c {
    public final String c;
    public int d;
    public final s5c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public r5c(s5c s5cVar, String str) {
        this.e = s5cVar;
        this.c = str;
        s5cVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = j47.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
