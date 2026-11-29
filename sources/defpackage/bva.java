package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bva implements Runnable {
    public final byte a = 0;
    public final sxa b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public bva(sxa sxaVar, ie ieVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = sxaVar;
        this.n = ieVar;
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
                sxa sxaVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                sxaVar.getClass();
                ((ie) this.n).b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        sxaVar.dismiss();
                        e0b.v(sxaVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Z1 = ye7.t1(sxaVar.a).Z1(j2);
                            if (Z1 != null) {
                                int max = Math.max(0, Z1.stargifts_count - 1);
                                Z1.stargifts_count = max;
                                if (max <= 0) {
                                    Z1.flags2 &= -257;
                                }
                            }
                            e0b.v(sxaVar.a, false).L();
                            e0b.v(sxaVar.a, false).Q(true);
                            if (!(S instanceof h2b)) {
                                h2b h2bVar = new h2b();
                                h2bVar.whenFullyVisible(new kta(h2bVar, j3, (byte) 1));
                                S.presentFragment(h2bVar);
                                return;
                            }
                            d41.b0(S).I(2131624221, nd6.M0(2131750148, null), nd6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        q4b q4bVar = new q4b(bundle);
                        ku0.g(sxaVar.a).h(j, true);
                        ku0.g(sxaVar.a).l(j);
                        q4bVar.whenFullyVisible(new kta(q4bVar, j3, (byte) 2));
                        S.presentFragment(q4bVar);
                        return;
                    } else if (tL_error != null) {
                        sxaVar.j().t(d41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        sxaVar.j().t(nd6.M0(2131743502, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                sxa sxaVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                rfc rfcVar = (rfc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    ye7.t1(sxaVar2.a).k4(tL_payments_paymentResult.updates.users, false);
                    ye7.t1(sxaVar2.a).d4(tL_payments_paymentResult.updates.chats, false);
                    e0b.v(sxaVar2.a, false).Q(false);
                    e0b.v(sxaVar2.a, false).M(j4);
                    e0b.v(sxaVar2.a, false).M(j5);
                    e0b.v(sxaVar2.a, false).L();
                    rfcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            zv1 ha = zv1.ha(j4);
                            ha.whenFullyVisible(new gva(sxaVar2, ha, j4, (byte) 1));
                            S2.presentFragment(ha);
                        } else {
                            v31 I = d41.b0(S2).I(2131624029, nd6.M0(2131749811, null), hm.S2(nd6.a0(null, null, 2131749812, sxaVar2.t1(), fh3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.c(new kva(sxaVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!ye7.t1(sxaVar2.a).j5()) {
                        sxaVar2.f2.setLoading(false);
                        e0b.d0(sxaVar2.getContext(), sxaVar2.J0);
                        return;
                    }
                    e0b v = e0b.v(sxaVar2.a, false);
                    n40 n40Var = new n40(sxaVar2, j6, j4, rfcVar, (byte) 15);
                    v.e = false;
                    v.n(n40Var, false, true);
                    v.e = true;
                    return;
                } else {
                    rfcVar.a(tL_error2);
                    sxaVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public bva(sxa sxaVar, TLObject tLObject, long j, long j2, rfc rfcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = sxaVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = rfcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
