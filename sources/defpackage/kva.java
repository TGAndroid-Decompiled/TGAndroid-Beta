package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class kva implements yjf {
    public final zxa a;
    public final long b;
    public final t11 c;
    public final long d;
    public final nxc e;
    public final wud f;
    public final i15 g;
    public final boolean h;
    public final String i;

    public kva(zxa zxaVar, long j, t11 t11Var, long j2, nxc nxcVar, wud wudVar, i15 i15Var, boolean z, String str) {
        this.a = zxaVar;
        this.b = j;
        this.c = t11Var;
        this.d = j2;
        this.e = nxcVar;
        this.f = wudVar;
        this.g = i15Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        s8d s8dVar;
        yjf yjfVar;
        drd drdVar = (drd) obj;
        long max = Math.max(0L, this.b) + drdVar.amount;
        zxa zxaVar = this.a;
        int i = (c.F(zxaVar.a).C() > max ? 1 : (c.F(zxaVar.a).C() == max ? 0 : -1));
        t11 t11Var = this.c;
        if (i < 0) {
            t11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
            String M0 = rf6.M0(2131742471, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.V(null, null, 2131742470, c.t(max, false));
            alertDialog$Builder.g(rf6.M0(2131742469, null), null);
            alertDialog$Builder.j(rf6.M0(2131742313, null), new nua(zxaVar, (byte) 2));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            s8dVar = gg7.w1(zxaVar.a).b2(Long.valueOf(j));
        } else {
            s8dVar = null;
        }
        final long e = zhf.h(zxaVar.a).e();
        final nxc nxcVar = this.e;
        final TLRPC.Document b = roe.b(nxcVar);
        final int i2 = zxaVar.a;
        c F = c.F(i2);
        av6 av6Var = new av6(zxaVar, t11Var, this.g, (byte) 17);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                yjfVar = null;
            } else {
                yjfVar = new yjf() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            l0b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = pm.X2(rf6.a0(null, null, 2131749764, str2, nth.s(j)));
                        } else {
                            a0 = rf6.a0(null, null, 2131749484, str2);
                        }
                        pm.h3(new lea((Object) null, b, a0, (byte) 18));
                    }
                };
            }
        } else {
            yjfVar = new yjf() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document = b;
                    if (!booleanValue) {
                        if (!z) {
                            pm.h3(new lea((Object) null, document, rf6.a0(null, null, 2131749484, str), (byte) 18));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    l0b v = l0b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    mz7.z(i4, nxcVar.slug, false, null);
                    pm.h3(new lea(new ze6((byte) 4, j2), document, rf6.M0(2131749980, null), (byte) 18));
                }
            };
        }
        F.j(s8dVar, this.f, drdVar, av6Var, yjfVar);
    }
}
