package defpackage;

import java.util.List;
public final class gkd implements tf4 {
    public vf4 a;
    public vmc b;
    public byte c;
    public long d;
    public ekd e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.uf4 r23, defpackage.w41 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkd.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        return j6e.a((xg3) uf4Var);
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
        ekd ekdVar = this.e;
        if (ekdVar != null) {
            ekdVar.b(j2);
        }
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.a = vf4Var;
        this.b = vf4Var.n1(0, 1);
        vf4Var.a0();
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
