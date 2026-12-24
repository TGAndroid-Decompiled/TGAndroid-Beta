package defpackage;
public class pdc {
    public final String c;
    public int d;
    public final qdc e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public pdc(qdc qdcVar, String str) {
        this.e = qdcVar;
        this.c = str;
        qdcVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = yz6.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
