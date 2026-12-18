package defpackage;

import java.util.List;
public final class shd implements pe4 {
    public re4 a;
    public rkc b;
    public byte c;
    public long d;
    public qhd e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.qe4 r23, defpackage.w31 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.shd.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        return u3e.a((tf3) qe4Var);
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
        qhd qhdVar = this.e;
        if (qhdVar != null) {
            qhdVar.b(j2);
        }
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.a = re4Var;
        this.b = re4Var.I1(0, 1);
        re4Var.E0();
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
