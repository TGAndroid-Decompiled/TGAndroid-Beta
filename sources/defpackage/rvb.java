package defpackage;
public class rvb {
    public final String c;
    public int d;
    public final svb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public rvb(svb svbVar, String str) {
        this.e = svbVar;
        this.c = str;
        svbVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = ow6.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
