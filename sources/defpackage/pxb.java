package defpackage;
public class pxb {
    public final String c;
    public int d;
    public final qxb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public pxb(qxb qxbVar, String str) {
        this.e = qxbVar;
        this.c = str;
        qxbVar.a++;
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
