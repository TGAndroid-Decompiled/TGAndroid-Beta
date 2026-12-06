package defpackage;

import java.util.List;
public final class s4d implements ia4 {
    public ka4 a;
    public p9c b;
    public byte c;
    public long d;
    public q4d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.ja4 r26, defpackage.z21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4d.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        return uqd.a((hd3) ja4Var);
    }

    @Override
    public final void d(long j, long j2) {
        byte b;
        if (j == 0) {
            b = 0;
        } else {
            b = 4;
        }
        this.c = b;
        q4d q4dVar = this.e;
        if (q4dVar != null) {
            q4dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.a = ka4Var;
        this.b = ka4Var.a0(0, 1);
        ka4Var.B();
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
