package defpackage;

import java.util.Collections;
import java.util.List;
public final class kb0 implements lz {
    public byte a;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public final lb0 a() {
        String str;
        nb0 nb0Var;
        xb0 xb0Var;
        if (this.a == 1 && (str = (String) this.c) != null && (nb0Var = (nb0) this.d) != null && (xb0Var = (xb0) this.e) != null) {
            return new lb0(this.b, str, nb0Var, xb0Var, (yb0) this.f, (cc0) this.g);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.a & 1) == 0) {
            sb.append(" timestamp");
        }
        if (((String) this.c) == null) {
            sb.append(" type");
        }
        if (((nb0) this.d) == null) {
            sb.append(" app");
        }
        if (((xb0) this.e) == null) {
            sb.append(" device");
        }
        dld.b(sw2.o("Missing required properties:", sb));
        return null;
    }

    @Override
    public final int b(x50 x50Var) {
        if (this.a == 2) {
            long j = this.b / 1000;
            x50Var.a = ghe.b0(Math.min(((td4) this.f).j(), j), j);
        }
        return this.a;
    }

    @Override
    public final x06 e() {
        jr jrVar = new jr(4);
        ta7 ta7Var = (ta7) this.e;
        String str = (String) ta7Var.c;
        if (str != null) {
            jrVar.x(1, str);
        }
        String str2 = (String) ta7Var.d;
        if (str2 != null) {
            jrVar.x(2, str2);
        }
        return jrVar.e(true);
    }

    @Override
    public final void release() {
        ((td4) this.f).h1();
        this.a = (byte) 0;
    }

    @Override
    public final void start() {
        td4 td4Var = (td4) this.f;
        kj0 d = ((vh3) this.g).d(((l14) this.d).a);
        td4Var.B1();
        List singletonList = Collections.singletonList(d);
        td4Var.B1();
        td4Var.B1();
        td4Var.p1(-1, -9223372036854775807L, singletonList, true);
        td4Var.d();
        this.a = (byte) 1;
    }
}
