package defpackage;
public class myb {
    public final String c;
    public int d;
    public final nyb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public myb(nyb nybVar, String str) {
        this.e = nybVar;
        this.c = str;
        nybVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = my6.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
