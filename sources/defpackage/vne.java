package defpackage;
public class vne {
    public final String c;
    public int d;
    public final wne e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public vne(wne wneVar, String str) {
        this.e = wneVar;
        this.c = str;
        wneVar.a++;
    }

    public String toString() {
        String r;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            r = "not done";
        } else {
            r = ss6.r(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(r);
        return sb.toString();
    }
}
