package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lza implements Runnable {
    public final byte a = 1;
    public final d2b b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public lza(d2b d2bVar, qd qdVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = d2bVar;
        this.n = qdVar;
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
                d2b d2bVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                d2bVar.getClass();
                ((qd) this.n).b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        d2bVar.dismiss();
                        o4b.v(d2bVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Y1 = kh7.s1(d2bVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            o4b.v(d2bVar.a, false).L();
                            o4b.v(d2bVar.a, false).Q(true);
                            if (!(S instanceof t6b)) {
                                t6b t6bVar = new t6b();
                                t6bVar.whenFullyVisible(new uxa(t6bVar, j3, (byte) 1));
                                S.presentFragment(t6bVar);
                                return;
                            }
                            c41.b0(S).I(2131624223, ag6.M0(2131750172, null), ag6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        c9b c9bVar = new c9b(bundle);
                        ju0.g(d2bVar.a).h(j, true);
                        ju0.g(d2bVar.a).l(j);
                        c9bVar.whenFullyVisible(new uxa(c9bVar, j3, (byte) 2));
                        S.presentFragment(c9bVar);
                        return;
                    } else if (tL_error != null) {
                        d2bVar.j().t(c41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        d2bVar.j().t(ag6.M0(2131743475, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                d2b d2bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                fkc fkcVar = (fkc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    kh7.s1(d2bVar2.a).k4(tL_payments_paymentResult.updates.users, false);
                    kh7.s1(d2bVar2.a).d4(tL_payments_paymentResult.updates.chats, false);
                    o4b.v(d2bVar2.a, false).Q(false);
                    o4b.v(d2bVar2.a, false).M(j4);
                    o4b.v(d2bVar2.a, false).M(j5);
                    o4b.v(d2bVar2.a, false).L();
                    fkcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            bw1 ga = bw1.ga(j4);
                            ga.whenFullyVisible(new tza(d2bVar2, ga, j4, (byte) 1));
                            S2.presentFragment(ga);
                        } else {
                            u31 I = c41.b0(S2).I(2131624029, ag6.M0(2131749835, null), pl.U2(ag6.a0(null, null, 2131749836, d2bVar2.n1(), uh3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new wza(d2bVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!kh7.s1(d2bVar2.a).j5()) {
                        d2bVar2.b2.setLoading(false);
                        o4b.d0(d2bVar2.getContext(), d2bVar2.H0);
                        return;
                    }
                    o4b v = o4b.v(d2bVar2.a, false);
                    l40 l40Var = new l40(d2bVar2, j6, j4, fkcVar, (byte) 15);
                    v.e = false;
                    v.n(l40Var, false, true);
                    v.e = true;
                    return;
                } else {
                    fkcVar.a(tL_error2);
                    d2bVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public lza(d2b d2bVar, TLObject tLObject, long j, long j2, fkc fkcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = d2bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = fkcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
