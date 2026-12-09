package defpackage;
public class d1c {
    public final String c;
    public int d;
    public final e1c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public d1c(e1c e1cVar, String str) {
        this.e = e1cVar;
        this.c = str;
        e1cVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = j07.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
