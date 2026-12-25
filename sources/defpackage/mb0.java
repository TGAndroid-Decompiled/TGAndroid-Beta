package defpackage;

import java.util.Collections;
import java.util.List;
public final class mb0 implements nz {
    public byte a;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public final nb0 a() {
        String str;
        pb0 pb0Var;
        zb0 zb0Var;
        if (this.a == 1 && (str = (String) this.c) != null && (pb0Var = (pb0) this.d) != null && (zb0Var = (zb0) this.e) != null) {
            return new nb0(this.b, str, pb0Var, zb0Var, (ac0) this.f, (ec0) this.g);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.a & 1) == 0) {
            sb.append(" timestamp");
        }
        if (((String) this.c) == null) {
            sb.append(" type");
        }
        if (((pb0) this.d) == null) {
            sb.append(" app");
        }
        if (((zb0) this.e) == null) {
            sb.append(" device");
        }
        qac.g(yw2.o("Missing required properties:", sb));
        return null;
    }

    @Override
    public final int b(z50 z50Var) {
        if (this.a == 2) {
            long j = this.b / 1000;
            z50Var.a = swc.b0(Math.min(((yd4) this.f).k(), j), j);
        }
        return this.a;
    }

    @Override
    public final b16 e() {
        lr lrVar = new lr(4);
        ma7 ma7Var = (ma7) this.e;
        String str = (String) ma7Var.c;
        if (str != null) {
            lrVar.x(1, str);
        }
        String str2 = (String) ma7Var.d;
        if (str2 != null) {
            lrVar.x(2, str2);
        }
        return lrVar.e(true);
    }

    @Override
    public final void release() {
        ((yd4) this.f).h1();
        this.a = (byte) 0;
    }

    @Override
    public final void start() {
        yd4 yd4Var = (yd4) this.f;
        nj0 d = ((bi3) this.g).d(((o14) this.d).a);
        yd4Var.B1();
        List singletonList = Collections.singletonList(d);
        yd4Var.B1();
        yd4Var.B1();
        yd4Var.p1(-1, -9223372036854775807L, singletonList, true);
        yd4Var.d();
        this.a = (byte) 1;
    }
}
