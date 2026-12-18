package defpackage;
public class kbc {
    public final String c;
    public int d;
    public final lbc e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public kbc(lbc lbcVar, String str) {
        this.e = lbcVar;
        this.c = str;
        lbcVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = ny6.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
