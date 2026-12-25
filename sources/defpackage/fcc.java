package defpackage;
public class fcc {
    public final String c;
    public int d;
    public final gcc e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public fcc(gcc gccVar, String str) {
        this.e = gccVar;
        this.c = str;
        gccVar.a++;
    }

    public String toString() {
        String q;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            q = "not done";
        } else {
            q = jz6.q(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(q);
        return sb.toString();
    }
}
