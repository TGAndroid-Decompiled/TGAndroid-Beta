package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uza implements Runnable {
    public final byte a = 1;
    public final m2b b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public uza(m2b m2bVar, wd wdVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = m2bVar;
        this.n = wdVar;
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
                m2b m2bVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                m2bVar.getClass();
                ((wd) this.n).d(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        m2bVar.dismiss();
                        x4b.v(m2bVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Y1 = qh7.s1(m2bVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            x4b.v(m2bVar.a, false).L();
                            x4b.v(m2bVar.a, false).Q(true);
                            if (!(S instanceof c7b)) {
                                c7b c7bVar = new c7b();
                                c7bVar.whenFullyVisible(new dya(c7bVar, j3, (byte) 1));
                                S.presentFragment(c7bVar);
                                return;
                            }
                            h41.b0(S).I(2131624224, fg6.M0(2131750173, null), fg6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        l9b l9bVar = new l9b(bundle);
                        ou0.g(m2bVar.a).h(j, true);
                        ou0.g(m2bVar.a).l(j);
                        l9bVar.whenFullyVisible(new dya(l9bVar, j3, (byte) 2));
                        S.presentFragment(l9bVar);
                        return;
                    } else if (tL_error != null) {
                        m2bVar.j().t(h41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        m2bVar.j().t(fg6.M0(2131743476, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                m2b m2bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                mkc mkcVar = (mkc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    qh7.s1(m2bVar2.a).k4(tL_payments_paymentResult.updates.users, false);
                    qh7.s1(m2bVar2.a).d4(tL_payments_paymentResult.updates.chats, false);
                    x4b.v(m2bVar2.a, false).Q(false);
                    x4b.v(m2bVar2.a, false).M(j4);
                    x4b.v(m2bVar2.a, false).M(j5);
                    x4b.v(m2bVar2.a, false).L();
                    mkcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            gw1 ga = gw1.ga(j4);
                            ga.whenFullyVisible(new c0b(m2bVar2, ga, j4, (byte) 1));
                            S2.presentFragment(ga);
                        } else {
                            z31 I = h41.b0(S2).I(2131624029, fg6.M0(2131749836, null), ul.U2(fg6.a0(null, null, 2131749837, m2bVar2.n1(), ai3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new f0b(m2bVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!qh7.s1(m2bVar2.a).j5()) {
                        m2bVar2.b2.setLoading(false);
                        x4b.d0(m2bVar2.getContext(), m2bVar2.H0);
                        return;
                    }
                    x4b v = x4b.v(m2bVar2.a, false);
                    q40 q40Var = new q40(m2bVar2, j6, j4, mkcVar, (byte) 15);
                    v.e = false;
                    v.n(q40Var, false, true);
                    v.e = true;
                    return;
                } else {
                    mkcVar.a(tL_error2);
                    m2bVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public uza(m2b m2bVar, TLObject tLObject, long j, long j2, mkc mkcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = m2bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = mkcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
