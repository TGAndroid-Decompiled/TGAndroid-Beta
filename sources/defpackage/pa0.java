package defpackage;

import java.util.Collections;
import java.util.List;
public final class pa0 implements sy {
    public byte a;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public final qa0 a() {
        String str;
        sa0 sa0Var;
        cb0 cb0Var;
        if (this.a == 1 && (str = (String) this.c) != null && (sa0Var = (sa0) this.d) != null && (cb0Var = (cb0) this.e) != null) {
            return new qa0(this.b, str, sa0Var, cb0Var, (db0) this.f, (hb0) this.g);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.a & 1) == 0) {
            sb.append(" timestamp");
        }
        if (((String) this.c) == null) {
            sb.append(" type");
        }
        if (((sa0) this.d) == null) {
            sb.append(" app");
        }
        if (((cb0) this.e) == null) {
            sb.append(" device");
        }
        une.b(os2.o("Missing required properties:", sb));
        return null;
    }

    @Override
    public final int b(d50 d50Var) {
        if (this.a == 2) {
            long j = this.b / 1000;
            d50Var.a = pjf.b0(Math.min(((e84) this.f).k(), j), j);
        }
        return this.a;
    }

    @Override
    public final zr5 e() {
        yq yqVar = new yq(4, (byte) 6);
        f17 f17Var = (f17) this.e;
        String str = (String) f17Var.c;
        if (str != null) {
            yqVar.y(1, str);
        }
        String str2 = (String) f17Var.d;
        if (str2 != null) {
            yqVar.y(2, str2);
        }
        return yqVar.e(true);
    }

    @Override
    public final void release() {
        ((e84) this.f).h1();
        this.a = (byte) 0;
    }

    @Override
    public final void start() {
        e84 e84Var = (e84) this.f;
        li0 d = ((kd3) this.g).d(((tw3) this.d).a);
        e84Var.B1();
        List singletonList = Collections.singletonList(d);
        e84Var.B1();
        e84Var.B1();
        e84Var.p1(-1, -9223372036854775807L, singletonList, true);
        e84Var.a();
        this.a = (byte) 1;
    }
}
