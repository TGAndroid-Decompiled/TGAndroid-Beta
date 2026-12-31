package defpackage;

import java.util.List;
public final class ja0 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public la0 g;
    public kb0 h;
    public jb0 i;
    public oa0 j;
    public List k;
    public int l;
    public byte m;

    public final ka0 a() {
        String str;
        String str2;
        la0 la0Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (la0Var = this.g) != null) {
            return new ka0(str, str2, this.c, this.d, this.e, this.f, la0Var, this.h, this.i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" generator");
        }
        if (this.b == null) {
            sb.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.g == null) {
            sb.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb.append(" generatorType");
        }
        une.b(os2.o("Missing required properties:", sb));
        return null;
    }
}
