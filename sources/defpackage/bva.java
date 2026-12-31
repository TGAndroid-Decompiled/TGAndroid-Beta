package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class bva implements yjf {
    public final zxa a;
    public final q05 b;
    public final xk c;
    public final nxc d;
    public final long e;
    public final TLRPC.TL_textWithEntities f;
    public final boolean g;

    public bva(zxa zxaVar, q05 q05Var, xk xkVar, nxc nxcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = zxaVar;
        this.b = q05Var;
        this.c = xkVar;
        this.d = nxcVar;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override
    public final void a(Object obj) {
        jqd jqdVar = (jqd) obj;
        final zxa zxaVar = this.a;
        zxaVar.e2.setLoading(false);
        final q05 q05Var = this.b;
        if (q05Var != null) {
            q05Var.z0(false);
        }
        if (jqdVar == null) {
            return;
        }
        dxa dxaVar = new dxa(this.c, jqdVar);
        Context context = zxaVar.getContext();
        wue wueVar = zxaVar.K0;
        int i = zxaVar.a;
        String s1 = zxaVar.s1();
        final nxc nxcVar = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        exa exaVar = new exa(context, wueVar, nxcVar, dxaVar, i, j, s1, false, new rjf() {
            @Override
            public final void a(Object obj2, Object obj3) {
                dxa dxaVar2 = (dxa) obj2;
                t11 t11Var = (t11) obj3;
                t11Var.d();
                zxa zxaVar2 = zxa.this;
                l0b u = l0b.u(zxaVar2.a, dxaVar2.a);
                jqd jqdVar2 = dxaVar2.b;
                nxc nxcVar2 = nxcVar;
                long j2 = j;
                u.f(jqdVar2, nxcVar2, j2, tL_textWithEntities, z, new y88(zxaVar2, t11Var, nxcVar2, j2, q05Var, (byte) 1));
            }
        });
        exaVar.p = tL_textWithEntities;
        exaVar.q = z;
        if (mz7.g(zxaVar.a, nxcVar, j)) {
            exaVar.k = new bu0(zxaVar, nxcVar, j, tL_textWithEntities, z, q05Var, (byte) 7);
        }
        exaVar.b();
    }
}
