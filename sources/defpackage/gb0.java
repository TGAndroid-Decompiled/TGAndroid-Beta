package defpackage;

import java.util.List;
public final class gb0 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public ib0 g;
    public hc0 h;
    public gc0 i;
    public lb0 j;
    public List k;
    public int l;
    public byte m;

    public final hb0 a() {
        String str;
        String str2;
        ib0 ib0Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (ib0Var = this.g) != null) {
            return new hb0(str, str2, this.c, this.d, this.e, this.f, ib0Var, this.h, this.i, this.j, this.k, this.l);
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
        qac.g(yw2.o("Missing required properties:", sb));
        return null;
    }
}
