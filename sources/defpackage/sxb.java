package defpackage;
public class sxb {
    public final String c;
    public int d;
    public final txb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public sxb(txb txbVar, String str) {
        this.e = txbVar;
        this.c = str;
        txbVar.a++;
    }

    public String toString() {
        String q;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            q = "not done";
        } else {
            q = sw6.q(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(q);
        return sb.toString();
    }
}
