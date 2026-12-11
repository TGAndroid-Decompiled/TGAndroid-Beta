package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class g0b implements Runnable {
    public final byte a = 0;
    public final d3b b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public g0b(d3b d3bVar, ce ceVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = d3bVar;
        this.n = ceVar;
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
                d3b d3bVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                d3bVar.getClass();
                ((ce) this.n).b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        d3bVar.dismiss();
                        o5b.v(d3bVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Y1 = li7.s1(d3bVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            o5b.v(d3bVar.a, false).L();
                            o5b.v(d3bVar.a, false).Q(true);
                            if (!(S instanceof t7b)) {
                                t7b t7bVar = new t7b();
                                t7bVar.whenFullyVisible(new tya(t7bVar, j3, (byte) 1));
                                S.presentFragment(t7bVar);
                                return;
                            }
                            m41.b0(S).I(2131624224, jh6.M0(2131750174, null), jh6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        cab cabVar = new cab(bundle);
                        tu0.g(d3bVar.a).h(j, true);
                        tu0.g(d3bVar.a).l(j);
                        cabVar.whenFullyVisible(new tya(cabVar, j3, (byte) 2));
                        S.presentFragment(cabVar);
                        return;
                    } else if (tL_error != null) {
                        d3bVar.j().t(m41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        d3bVar.j().t(jh6.M0(2131743453, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                d3b d3bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                xkc xkcVar = (xkc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    li7.s1(d3bVar2.a).k4(tL_payments_paymentResult.updates.users, false);
                    li7.s1(d3bVar2.a).d4(tL_payments_paymentResult.updates.chats, false);
                    o5b.v(d3bVar2.a, false).Q(false);
                    o5b.v(d3bVar2.a, false).M(j4);
                    o5b.v(d3bVar2.a, false).M(j5);
                    o5b.v(d3bVar2.a, false).L();
                    xkcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            hw1 ha = hw1.ha(j4);
                            ha.whenFullyVisible(new q0b(d3bVar2, ha, j4, (byte) 1));
                            S2.presentFragment(ha);
                        } else {
                            e41 I = m41.b0(S2).I(2131624029, jh6.M0(2131749838, null), am.V2(jh6.a0(null, null, 2131749839, d3bVar2.o1(), fi3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new u0b(d3bVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!li7.s1(d3bVar2.a).j5()) {
                        d3bVar2.b2.setLoading(false);
                        o5b.d0(d3bVar2.getContext(), d3bVar2.H0);
                        return;
                    }
                    o5b v = o5b.v(d3bVar2.a, false);
                    v40 v40Var = new v40(d3bVar2, j6, j4, xkcVar, (byte) 15);
                    v.e = false;
                    v.n(v40Var, false, true);
                    v.e = true;
                    return;
                } else {
                    xkcVar.a(tL_error2);
                    d3bVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public g0b(d3b d3bVar, TLObject tLObject, long j, long j2, xkc xkcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = d3bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = xkcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
