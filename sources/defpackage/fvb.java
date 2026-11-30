package defpackage;
public class fvb {
    public final String c;
    public int d;
    public final gvb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public fvb(gvb gvbVar, String str) {
        this.e = gvbVar;
        this.c = str;
        gvbVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = uv6.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
