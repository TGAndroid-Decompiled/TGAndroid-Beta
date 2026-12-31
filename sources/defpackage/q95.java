package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class q95 implements rjf {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final TLObject g;
    public final Object h;
    public final Object i;

    public q95(aa5 aa5Var, g95 g95Var, fvd fvdVar, t1d t1dVar, String str, byte[] bArr, long j, int i) {
        this.d = aa5Var;
        this.e = g95Var;
        this.f = fvdVar;
        this.g = t1dVar;
        this.h = str;
        this.i = bArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                aa5 aa5Var = (aa5) this.d;
                g95 g95Var = (g95) this.e;
                fvd fvdVar = (fvd) this.f;
                t1d t1dVar = (t1d) this.g;
                String str = (String) this.h;
                byte[] bArr = (byte[]) this.i;
                long j = this.c;
                int i = this.b;
                v75 v75Var = (v75) obj;
                String str2 = (String) obj2;
                aa5Var.getClass();
                if (v75Var != null && str2 == null) {
                    v75 b = v75Var.b();
                    Utilities.e.b(new lt0(aa5Var, fvdVar, t1dVar, b, str, bArr, new ye2(b, g95Var, (byte) 25), j, i));
                    return;
                }
                aa5Var.h = false;
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                g95Var.a(null, str2);
                return;
            default:
                zxa zxaVar = (zxa) this.d;
                jua juaVar = (jua) this.e;
                c cVar = (c) this.f;
                int i2 = this.b;
                long j2 = this.c;
                nxc nxcVar = (nxc) this.g;
                hp2 hp2Var = (hp2) this.h;
                av6 av6Var = (av6) this.i;
                drd drdVar = (drd) obj;
                jxb jxbVar = (jxb) obj2;
                if (drdVar == null) {
                    zxaVar.U0().f0(jxbVar, false);
                    juaVar.run();
                    return;
                } else if (cVar.C() < drdVar.amount) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                    alertDialog$Builder.a.V = rf6.M0(2131742471, null);
                    alertDialog$Builder.a.X = rf6.V(null, null, 2131742470, c.t(drdVar.amount, false));
                    alertDialog$Builder.g(rf6.M0(2131742469, null), null);
                    alertDialog$Builder.j(rf6.M0(2131742313, null), new qi(zxaVar, i2, (byte) 22));
                    alertDialog$Builder.o();
                    juaVar.run();
                    return;
                } else {
                    cVar.j(gg7.w1(i2).b2(Long.valueOf(j2)), cVar.g(nxcVar), drdVar, new li9(zxaVar, juaVar, (byte) 15), new zg1(zxaVar, hp2Var, nxcVar, av6Var, i2, j2));
                    return;
                }
        }
    }

    public q95(zxa zxaVar, jua juaVar, c cVar, int i, long j, nxc nxcVar, hp2 hp2Var, av6 av6Var) {
        this.d = zxaVar;
        this.e = juaVar;
        this.f = cVar;
        this.b = i;
        this.c = j;
        this.g = nxcVar;
        this.h = hp2Var;
        this.i = av6Var;
    }
}
