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
        rfe.b(eu2.o("Missing required properties:", sb));
        return null;
    }

    @Override
    public final int b(i50 i50Var) {
        if (this.a == 2) {
            long j = this.b / 1000;
            i50Var.a = lbf.b0(Math.min(((fa4) this.f).k(), j), j);
        }
        return this.a;
    }

    @Override
    public final jv5 e() {
        wq wqVar = new wq(4);
        d57 d57Var = (d57) this.e;
        String str = (String) d57Var.c;
        if (str != null) {
            wqVar.x(1, str);
        }
        String str2 = (String) d57Var.d;
        if (str2 != null) {
            wqVar.x(2, str2);
        }
        return wqVar.d(true);
    }

    @Override
    public final void release() {
        ((fa4) this.f).h1();
        this.a = (byte) 0;
    }

    @Override
    public final void start() {
        fa4 fa4Var = (fa4) this.f;
        ri0 d = ((bf3) this.g).d(((ky3) this.d).a);
        fa4Var.B1();
        List singletonList = Collections.singletonList(d);
        fa4Var.B1();
        fa4Var.B1();
        fa4Var.p1(-1, -9223372036854775807L, singletonList, true);
        fa4Var.a();
        this.a = (byte) 1;
    }
}
