package defpackage;

import java.util.List;
public final class u90 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public w90 g;
    public va0 h;
    public ua0 i;
    public z90 j;
    public List k;
    public int l;
    public byte m;

    public final v90 a() {
        String str;
        String str2;
        w90 w90Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (w90Var = this.g) != null) {
            return new v90(str, str2, this.c, this.d, this.e, this.f, w90Var, this.h, this.i, this.j, this.k, this.l);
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
        xpb.d(ku2.n("Missing required properties:", sb));
        return null;
    }
}
