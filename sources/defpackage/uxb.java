package defpackage;
public class uxb {
    public final String c;
    public int d;
    public final vxb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public uxb(vxb vxbVar, String str) {
        this.e = vxbVar;
        this.c = str;
        vxbVar.a++;
    }

    public String toString() {
        String q;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            q = "not done";
        } else {
            q = rw6.q(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(q);
        return sb.toString();
    }
}
