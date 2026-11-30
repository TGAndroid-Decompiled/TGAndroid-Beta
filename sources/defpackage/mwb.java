package defpackage;
public class mwb {
    public final String c;
    public int d;
    public final nwb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public mwb(nwb nwbVar, String str) {
        this.e = nwbVar;
        this.c = str;
        nwbVar.a++;
    }

    public String toString() {
        String q;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            q = "not done";
        } else {
            q = uv6.q(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(q);
        return sb.toString();
    }
}
