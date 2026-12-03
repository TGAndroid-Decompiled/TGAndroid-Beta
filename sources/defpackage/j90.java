package defpackage;

import java.util.List;
public final class j90 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public l90 g;
    public ka0 h;
    public ja0 i;
    public o90 j;
    public List k;
    public int l;
    public byte m;

    public final k90 a() {
        String str;
        String str2;
        l90 l90Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (l90Var = this.g) != null) {
            return new k90(str, str2, this.c, this.d, this.e, this.f, l90Var, this.h, this.i, this.j, this.k, this.l);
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
        jnb.g(wt2.o("Missing required properties:", sb));
        return null;
    }
}
