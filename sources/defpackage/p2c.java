package defpackage;
public class p2c {
    public final String c;
    public int d;
    public final q2c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public p2c(q2c q2cVar, String str) {
        this.e = q2cVar;
        this.c = str;
        q2cVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = a37.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
