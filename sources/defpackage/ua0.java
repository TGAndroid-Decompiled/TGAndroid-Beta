package defpackage;

import java.util.Collections;
import java.util.List;
public final class ua0 implements wy {
    public byte a;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public final va0 a() {
        String str;
        xa0 xa0Var;
        hb0 hb0Var;
        if (this.a == 1 && (str = (String) this.c) != null && (xa0Var = (xa0) this.d) != null && (hb0Var = (hb0) this.e) != null) {
            return new va0(this.b, str, xa0Var, hb0Var, (ib0) this.f, (mb0) this.g);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.a & 1) == 0) {
            sb.append(" timestamp");
        }
        if (((String) this.c) == null) {
            sb.append(" type");
        }
        if (((xa0) this.d) == null) {
            sb.append(" app");
        }
        if (((hb0) this.e) == null) {
            sb.append(" device");
        }
        vce.b(du2.o("Missing required properties:", sb));
        return null;
    }

    @Override
    public final int b(i50 i50Var) {
        if (this.a == 2) {
            long j = this.b / 1000;
            i50Var.a = t7f.b0(Math.min(((ea4) this.f).k(), j), j);
        }
        return this.a;
    }

    @Override
    public final hv5 e() {
        wq wqVar = new wq(4);
        w37 w37Var = (w37) this.e;
        String str = (String) w37Var.c;
        if (str != null) {
            wqVar.x(1, str);
        }
        String str2 = (String) w37Var.d;
        if (str2 != null) {
            wqVar.x(2, str2);
        }
        return wqVar.d(true);
    }

    @Override
    public final void release() {
        ((ea4) this.f).h1();
        this.a = (byte) 0;
    }

    @Override
    public final void start() {
        ea4 ea4Var = (ea4) this.f;
        ri0 d = ((af3) this.g).d(((jy3) this.d).a);
        ea4Var.B1();
        List singletonList = Collections.singletonList(d);
        ea4Var.B1();
        ea4Var.B1();
        ea4Var.p1(-1, -9223372036854775807L, singletonList, true);
        ea4Var.a();
        this.a = (byte) 1;
    }
}
