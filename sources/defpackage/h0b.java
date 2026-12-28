package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class h0b implements Runnable {
    public final byte a = 1;
    public final c3b b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public h0b(c3b c3bVar, ze zeVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = c3bVar;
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
                c3b c3bVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                c3bVar.getClass();
                ((ze) this.n).b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (emb.d(hqb.boolTrue, tLObject)) {
                        c3bVar.dismiss();
                        o5b.v(c3bVar.a, false).M(j);
                        if (j >= 0) {
                            rzc c2 = gj7.w1(c3bVar.a).c2(j2);
                            if (c2 != null) {
                                int max = Math.max(0, c2.stargifts_count - 1);
                                c2.stargifts_count = max;
                                if (max <= 0) {
                                    c2.flags2 &= -257;
                                }
                            }
                            o5b.v(c3bVar.a, false).L();
                            o5b.v(c3bVar.a, false).Q(true);
                            if (!(T instanceof s7b)) {
                                s7b s7bVar = new s7b();
                                s7bVar.whenFullyVisible(new vx9(s7bVar, j3, (byte) 4));
                                T.presentFragment(s7bVar);
                                return;
                            }
                            u41.b0(T).I(2131624238, ki6.M0(2131750099, null), ki6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        z9b z9bVar = new z9b(bundle);
                        bv0.g(c3bVar.a).h(j, true);
                        bv0.g(c3bVar.a).l(j);
                        z9bVar.whenFullyVisible(new vx9(z9bVar, j3, (byte) 5));
                        T.presentFragment(z9bVar);
                        return;
                    } else if (tL_error != null) {
                        c3bVar.i().t(u41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        c3bVar.i().t(ki6.M0(2131743328, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                c3b c3bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                d8f d8fVar = (d8f) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof gfd) {
                    gfd gfdVar = (gfd) tLObject2;
                    gj7.w1(c3bVar2.a).q4(gfdVar.updates.users, false);
                    gj7.w1(c3bVar2.a).j4(gfdVar.updates.chats, false);
                    o5b.v(c3bVar2.a, false).Q(false);
                    o5b.v(c3bVar2.a, false).M(j4);
                    o5b.v(c3bVar2.a, false).M(j5);
                    o5b.v(c3bVar2.a, false).L();
                    d8fVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            yv1 ra = yv1.ra(j4);
                            ra.whenFullyVisible(new q0b(c3bVar2, ra, j4, (byte) 1));
                            T2.presentFragment(ra);
                        } else {
                            n41 I = u41.b0(T2).I(2131624029, ki6.M0(2131749763, null), nm.X2(ki6.a0(null, null, 2131749764, c3bVar2.r1(), fj3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new s0b(c3bVar2, gfdVar, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!gj7.w1(c3bVar2.a).p5()) {
                        c3bVar2.e2.setLoading(false);
                        o5b.d0(c3bVar2.getContext(), c3bVar2.K0);
                        return;
                    }
                    o5b v = o5b.v(c3bVar2.a, false);
                    p50 p50Var = new p50(c3bVar2, j6, j4, d8fVar, (byte) 15);
                    v.e = false;
                    v.n(p50Var, false, true);
                    v.e = true;
                    return;
                } else {
                    d8fVar.a(tL_error2);
                    c3bVar2.i().g0(tL_error2, false);
                    return;
                }
        }
    }

    public h0b(c3b c3bVar, TLObject tLObject, long j, long j2, d8f d8fVar, TLRPC.TL_error tL_error, long j3) {
        this.b = c3bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = d8fVar;
        this.f = tL_error;
        this.h = j3;
    }
}
