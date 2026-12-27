package defpackage;
public class twd {
    public final String c;
    public int d;
    public final uwd e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public twd(uwd uwdVar, String str) {
        this.e = uwdVar;
        this.c = str;
        uwdVar.a++;
    }

    public String toString() {
        String q;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            q = "not done";
        } else {
            q = qz6.q(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(q);
        return sb.toString();
    }
}
