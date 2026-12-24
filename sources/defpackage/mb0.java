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
        w5c.h(ax2.o("Missing required properties:", sb));
        return null;
    }

    @Override
    public final int b(z50 z50Var) {
        if (this.a == 2) {
            long j = this.b / 1000;
            z50Var.a = ayc.b0(Math.min(((ae4) this.f).k(), j), j);
        }
        return this.a;
    }

    @Override
    public final f16 e() {
        lr lrVar = new lr(4);
        bb7 bb7Var = (bb7) this.e;
        String str = (String) bb7Var.c;
        if (str != null) {
            lrVar.x(1, str);
        }
        String str2 = (String) bb7Var.d;
        if (str2 != null) {
            lrVar.x(2, str2);
        }
        return lrVar.e(true);
    }

    @Override
    public final void release() {
        ((ae4) this.f).h1();
        this.a = (byte) 0;
    }

    @Override
    public final void start() {
        ae4 ae4Var = (ae4) this.f;
        nj0 d = ((di3) this.g).d(((q14) this.d).a);
        ae4Var.B1();
        List singletonList = Collections.singletonList(d);
        ae4Var.B1();
        ae4Var.B1();
        ae4Var.p1(-1, -9223372036854775807L, singletonList, true);
        ae4Var.d();
        this.a = (byte) 1;
    }
}
