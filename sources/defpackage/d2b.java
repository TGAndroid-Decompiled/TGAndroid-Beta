package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d2b implements Runnable {
    public final byte a = 1;
    public final v4b b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public d2b(v4b v4bVar, ze zeVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = v4bVar;
        this.n = zeVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.h = j3;
        this.f = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v4b v4bVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                v4bVar.getClass();
                ((ze) this.n).b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (mob.d(psb.boolTrue, tLObject)) {
                        v4bVar.dismiss();
                        h7b.v(v4bVar.a, false).M(j);
                        if (j >= 0) {
                            l2d c2 = mk7.w1(v4bVar.a).c2(j2);
                            if (c2 != null) {
                                int max = Math.max(0, c2.stargifts_count - 1);
                                c2.stargifts_count = max;
                                if (max <= 0) {
                                    c2.flags2 &= -257;
                                }
                            }
                            h7b.v(v4bVar.a, false).L();
                            h7b.v(v4bVar.a, false).Q(true);
                            if (!(T instanceof l9b)) {
                                l9b l9bVar = new l9b();
                                l9bVar.whenFullyVisible(new xy9(l9bVar, j3, (byte) 5));
                                T.presentFragment(l9bVar);
                                return;
                            }
                            v41.b0(T).I(2131624238, fj6.M0(2131750099, null), fj6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        sbb sbbVar = new sbb(bundle);
                        bv0.g(v4bVar.a).h(j, true);
                        bv0.g(v4bVar.a).l(j);
                        sbbVar.whenFullyVisible(new xy9(sbbVar, j3, (byte) 6));
                        T.presentFragment(sbbVar);
                        return;
                    } else if (tL_error != null) {
                        v4bVar.i().t(v41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        v4bVar.i().t(fj6.M0(2131743294, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                v4b v4bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                ubf ubfVar = (ubf) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof aid) {
                    aid aidVar = (aid) tLObject2;
                    mk7.w1(v4bVar2.a).o4(aidVar.updates.users, false);
                    mk7.w1(v4bVar2.a).h4(aidVar.updates.chats, false);
                    h7b.v(v4bVar2.a, false).Q(false);
                    h7b.v(v4bVar2.a, false).M(j4);
                    h7b.v(v4bVar2.a, false).M(j5);
                    h7b.v(v4bVar2.a, false).L();
                    ubfVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            yv1 ra = yv1.ra(j4);
                            ra.whenFullyVisible(new l2b(v4bVar2, ra, j4, (byte) 1));
                            T2.presentFragment(ra);
                        } else {
                            o41 I = v41.b0(T2).I(2131624029, fj6.M0(2131749763, null), nm.X2(fj6.a0(null, null, 2131749764, v4bVar2.r1(), gj3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new m2b(v4bVar2, aidVar, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!mk7.w1(v4bVar2.a).n5()) {
                        v4bVar2.e2.setLoading(false);
                        h7b.d0(v4bVar2.getContext(), v4bVar2.K0);
                        return;
                    }
                    h7b v = h7b.v(v4bVar2.a, false);
                    p50 p50Var = new p50(v4bVar2, j6, j4, ubfVar, (byte) 16);
                    v.e = false;
                    v.n(p50Var, false, true);
                    v.e = true;
                    return;
                } else {
                    ubfVar.a(tL_error2);
                    v4bVar2.i().g0(tL_error2, false);
                    return;
                }
        }
    }

    public d2b(v4b v4bVar, TLObject tLObject, long j, long j2, ubf ubfVar, TLRPC.TL_error tL_error, long j3) {
        this.b = v4bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = ubfVar;
        this.f = tL_error;
        this.h = j3;
    }
}
