package defpackage;
public class nyb {
    public final String c;
    public int d;
    public final oyb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public nyb(oyb oybVar, String str) {
        this.e = oybVar;
        this.c = str;
        oybVar.a++;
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
