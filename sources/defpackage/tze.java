package defpackage;
public class tze {
    public final String c;
    public int d;
    public final uze e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public tze(uze uzeVar, String str) {
        this.e = uzeVar;
        this.c = str;
        uzeVar.a++;
    }

    public String toString() {
        String r;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            r = "not done";
        } else {
            r = zo6.r(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(r);
        return sb.toString();
    }
}
