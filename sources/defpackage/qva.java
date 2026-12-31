package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qva implements Runnable {
    public final byte a = 0;
    public final zxa b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final jxb f;
    public final long h;
    public final Object n;

    public qva(zxa zxaVar, bf bfVar, TLObject tLObject, long j, long j2, long j3, jxb jxbVar) {
        this.b = zxaVar;
        this.n = bfVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.h = j3;
        this.f = jxbVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zxa zxaVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                jxb jxbVar = this.f;
                zxaVar.getClass();
                ((bf) this.n).b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (loa.d(flb.boolTrue, tLObject)) {
                        zxaVar.dismiss();
                        l0b.v(zxaVar.a, false).M(j);
                        if (j >= 0) {
                            t8d c2 = gg7.w1(zxaVar.a).c2(j2);
                            if (c2 != null) {
                                int max = Math.max(0, c2.stargifts_count - 1);
                                c2.stargifts_count = max;
                                if (max <= 0) {
                                    c2.flags2 &= -257;
                                }
                            }
                            l0b.v(zxaVar.a, false).L();
                            l0b.v(zxaVar.a, false).Q(true);
                            if (!(T instanceof n2b)) {
                                n2b n2bVar = new n2b();
                                n2bVar.whenFullyVisible(new ys9(n2bVar, j3, (byte) 5));
                                T.presentFragment(n2bVar);
                                return;
                            }
                            j41.b0(T).I(2131624238, rf6.M0(2131750099, null), rf6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        t4b t4bVar = new t4b(bundle);
                        qu0.g(zxaVar.a).h(j, true);
                        qu0.g(zxaVar.a).l(j);
                        t4bVar.whenFullyVisible(new ys9(t4bVar, j3, (byte) 6));
                        T.presentFragment(t4bVar);
                        return;
                    } else if (jxbVar != null) {
                        zxaVar.j().t(j41.W(jxbVar.text), null).k(false);
                        return;
                    } else {
                        zxaVar.j().t(rf6.M0(2131743292, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                zxa zxaVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                yjf yjfVar = (yjf) this.n;
                jxb jxbVar2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof pqd) {
                    pqd pqdVar = (pqd) tLObject2;
                    gg7.w1(zxaVar2.a).o4(pqdVar.updates.users, false);
                    gg7.w1(zxaVar2.a).h4(pqdVar.updates.chats, false);
                    l0b.v(zxaVar2.a, false).Q(false);
                    l0b.v(zxaVar2.a, false).M(j4);
                    l0b.v(zxaVar2.a, false).M(j5);
                    l0b.v(zxaVar2.a, false).L();
                    yjfVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            wu1 ra = wu1.ra(j4);
                            ra.whenFullyVisible(new sva(zxaVar2, ra, j4, (byte) 1));
                            T2.presentFragment(ra);
                        } else {
                            c41 I = j41.b0(T2).I(2131624029, rf6.M0(2131749763, null), pm.X2(rf6.a0(null, null, 2131749764, zxaVar2.s1(), nth.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new xva(zxaVar2, pqdVar, (byte) 1));
                    return;
                } else if (jxbVar2 != null && "BALANCE_TOO_LOW".equals(jxbVar2.text)) {
                    if (!gg7.w1(zxaVar2.a).n5()) {
                        zxaVar2.e2.setLoading(false);
                        l0b.d0(zxaVar2.getContext(), zxaVar2.K0);
                        return;
                    }
                    l0b v = l0b.v(zxaVar2.a, false);
                    k50 k50Var = new k50(zxaVar2, j6, j4, yjfVar, (byte) 16);
                    v.e = false;
                    v.n(k50Var, false, true);
                    v.e = true;
                    return;
                } else {
                    yjfVar.a(jxbVar2);
                    zxaVar2.j().f0(jxbVar2, false);
                    return;
                }
        }
    }

    public qva(zxa zxaVar, TLObject tLObject, long j, long j2, yjf yjfVar, jxb jxbVar, long j3) {
        this.b = zxaVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = yjfVar;
        this.f = jxbVar;
        this.h = j3;
    }
}
