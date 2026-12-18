package defpackage;

import java.util.Collections;
import java.util.List;
public final class ma0 implements ny {
    public byte a;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public final na0 a() {
        String str;
        pa0 pa0Var;
        za0 za0Var;
        if (this.a == 1 && (str = (String) this.c) != null && (pa0Var = (pa0) this.d) != null && (za0Var = (za0) this.e) != null) {
            return new na0(this.b, str, pa0Var, za0Var, (ab0) this.f, (eb0) this.g);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.a & 1) == 0) {
            sb.append(" timestamp");
        }
        if (((String) this.c) == null) {
            sb.append(" type");
        }
        if (((pa0) this.d) == null) {
            sb.append(" app");
        }
        if (((za0) this.e) == null) {
            sb.append(" device");
        }
        wzb.b(xv2.o("Missing required properties:", sb));
        return null;
    }

    @Override
    public final int b(z40 z40Var) {
        if (this.a == 2) {
            long j = this.b / 1000;
            z40Var.a = ovc.b0(Math.min(((vc4) this.f).k(), j), j);
        }
        return this.a;
    }

    @Override
    public final yz5 e() {
        lq lqVar = new lq(4);
        p97 p97Var = (p97) this.e;
        String str = (String) p97Var.c;
        if (str != null) {
            lqVar.x(1, str);
        }
        String str2 = (String) p97Var.d;
        if (str2 != null) {
            lqVar.x(2, str2);
        }
        return lqVar.d(true);
    }

    @Override
    public final void release() {
        ((vc4) this.f).h1();
        this.a = (byte) 0;
    }

    @Override
    public final void start() {
        vc4 vc4Var = (vc4) this.f;
        ni0 d = ((zg3) this.g).d(((j04) this.d).a);
        vc4Var.B1();
        List singletonList = Collections.singletonList(d);
        vc4Var.B1();
        vc4Var.B1();
        vc4Var.p1(-1, -9223372036854775807L, singletonList, true);
        vc4Var.d();
        this.a = (byte) 1;
    }
}
