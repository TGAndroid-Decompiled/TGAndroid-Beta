package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s1b implements Runnable {
    public final byte a = 0;
    public final s4b b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public s1b(s4b s4bVar, de deVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = s4bVar;
        this.n = deVar;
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
                s4b s4bVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                s4bVar.getClass();
                ((de) this.n).b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        s4bVar.dismiss();
                        d7b.v(s4bVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Y1 = lj7.s1(s4bVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            d7b.v(s4bVar.a, false).L();
                            d7b.v(s4bVar.a, false).Q(true);
                            if (!(S instanceof j9b)) {
                                j9b j9bVar = new j9b();
                                j9bVar.whenFullyVisible(new g0b(j9bVar, j3, (byte) 1));
                                S.presentFragment(j9bVar);
                                return;
                            }
                            m41.b0(S).I(2131624224, hi6.M0(2131750170, null), hi6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        sbb sbbVar = new sbb(bundle);
                        tu0.g(s4bVar.a).h(j, true);
                        tu0.g(s4bVar.a).l(j);
                        sbbVar.whenFullyVisible(new g0b(sbbVar, j3, (byte) 2));
                        S.presentFragment(sbbVar);
                        return;
                    } else if (tL_error != null) {
                        s4bVar.j().t(m41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        s4bVar.j().t(hi6.M0(2131743437, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                s4b s4bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                xmc xmcVar = (xmc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    lj7.s1(s4bVar2.a).k4(tL_payments_paymentResult.updates.users, false);
                    lj7.s1(s4bVar2.a).d4(tL_payments_paymentResult.updates.chats, false);
                    d7b.v(s4bVar2.a, false).Q(false);
                    d7b.v(s4bVar2.a, false).M(j4);
                    d7b.v(s4bVar2.a, false).M(j5);
                    d7b.v(s4bVar2.a, false).L();
                    xmcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            gw1 da = gw1.da(j4);
                            da.whenFullyVisible(new c2b(s4bVar2, da, j4, (byte) 1));
                            S2.presentFragment(da);
                        } else {
                            e41 I = m41.b0(S2).I(2131624029, hi6.M0(2131749834, null), bm.V2(hi6.a0(null, null, 2131749835, s4bVar2.o1(), si3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new g2b(s4bVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!lj7.s1(s4bVar2.a).j5()) {
                        s4bVar2.b2.setLoading(false);
                        d7b.d0(s4bVar2.getContext(), s4bVar2.H0);
                        return;
                    }
                    d7b v = d7b.v(s4bVar2.a, false);
                    w40 w40Var = new w40(s4bVar2, j6, j4, xmcVar, (byte) 15);
                    v.e = false;
                    v.n(w40Var, false, true);
                    v.e = true;
                    return;
                } else {
                    xmcVar.a(tL_error2);
                    s4bVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public s1b(s4b s4bVar, TLObject tLObject, long j, long j2, xmc xmcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = s4bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = xmcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
