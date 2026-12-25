package defpackage;
public final class rj7 implements jba {
    public final f45 a;
    public final stc b;
    public final hf4 c;

    public rj7(stc stcVar, hf4 hf4Var, f45 f45Var) {
        this.b = stcVar;
        hf4Var.getClass();
        this.c = hf4Var;
        this.a = f45Var;
    }

    @Override
    public final f45 a() {
        f45 f45Var = this.a;
        if (k09.B(f45Var)) {
            return f45Var.i();
        }
        return ((d45) f45Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        mba.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        rtc rtcVar = ((f45) obj).unknownFields;
        if (rtcVar.e) {
            rtcVar.e = false;
        }
        this.c.getClass();
        yw2.u(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        yw2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(f45 f45Var, f45 f45Var2) {
        this.b.getClass();
        if (!f45Var.unknownFields.equals(f45Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(f45 f45Var) {
        this.b.getClass();
        return f45Var.unknownFields.hashCode();
    }

    @Override
    public final void g(Object obj, wvd wvdVar) {
        this.c.getClass();
        yw2.u(obj);
        throw null;
    }

    @Override
    public final int h(f45 f45Var) {
        this.b.getClass();
        rtc rtcVar = f45Var.unknownFields;
        int i = rtcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < rtcVar.a; i3++) {
            int h = mp2.h(rtcVar.b[i3] >>> 3) + mp2.g(2);
            int g = mp2.g(3);
            int size = ((o81) rtcVar.c[i3]).size();
            i2 += mp2.h(size) + size + g + h + (mp2.g(1) << 1);
        }
        rtcVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, xh0 xh0Var, gf4 gf4Var) {
        this.b.getClass();
        stc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
