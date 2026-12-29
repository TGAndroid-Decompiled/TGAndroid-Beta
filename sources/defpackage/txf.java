package defpackage;

import java.util.List;
public final class txf implements xb4 {
    public zb4 a;
    public e0f b;
    public byte c;
    public long d;
    public rxf e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.yb4 r23, defpackage.p31 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.txf.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        return rjg.a((td3) yb4Var);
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
        rxf rxfVar = this.e;
        if (rxfVar != null) {
            rxfVar.b(j2);
        }
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.a = zb4Var;
        this.b = zb4Var.Z0(0, 1);
        zb4Var.z0();
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
