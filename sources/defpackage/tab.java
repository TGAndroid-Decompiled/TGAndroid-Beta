package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tab implements Runnable {
    public final byte a = 0;
    public final ndb b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public tab(ndb ndbVar, ef efVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = ndbVar;
        this.n = efVar;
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
                ndb ndbVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                ndbVar.getClass();
                ((ef) this.n).b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        ndbVar.dismiss();
                        zfb.v(ndbVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull c2 = cq7.w1(ndbVar.a).c2(j2);
                            if (c2 != null) {
                                int max = Math.max(0, c2.stargifts_count - 1);
                                c2.stargifts_count = max;
                                if (max <= 0) {
                                    c2.flags2 &= -257;
                                }
                            }
                            zfb.v(ndbVar.a, false).L();
                            zfb.v(ndbVar.a, false).Q(true);
                            if (!(T instanceof eib)) {
                                eib eibVar = new eib();
                                eibVar.whenFullyVisible(new t5a(eibVar, j3, (byte) 5));
                                T.presentFragment(eibVar);
                                return;
                            }
                            b61.b0(T).I(2131624238, uo6.M0(2131750099, null), uo6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        mkb mkbVar = new mkb(bundle);
                        fw0.g(ndbVar.a).h(j, true);
                        fw0.g(ndbVar.a).l(j);
                        mkbVar.whenFullyVisible(new t5a(mkbVar, j3, (byte) 6));
                        T.presentFragment(mkbVar);
                        return;
                    } else if (tL_error != null) {
                        ndbVar.j().t(b61.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        ndbVar.j().t(uo6.M0(2131743328, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                ndb ndbVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                cxc cxcVar = (cxc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    cq7.w1(ndbVar2.a).p4(tL_payments_paymentResult.updates.users, false);
                    cq7.w1(ndbVar2.a).i4(tL_payments_paymentResult.updates.chats, false);
                    zfb.v(ndbVar2.a, false).Q(false);
                    zfb.v(ndbVar2.a, false).M(j4);
                    zfb.v(ndbVar2.a, false).M(j5);
                    zfb.v(ndbVar2.a, false).L();
                    cxcVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            wx1 oa = wx1.oa(j4);
                            oa.whenFullyVisible(new cbb(ndbVar2, oa, j4, (byte) 1));
                            T2.presentFragment(oa);
                        } else {
                            u51 I = b61.b0(T2).I(2131624029, uo6.M0(2131749763, null), cn.W2(uo6.a0(null, null, 2131749764, ndbVar2.r1(), im3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new dbb(ndbVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!cq7.w1(ndbVar2.a).o5()) {
                        ndbVar2.e2.setLoading(false);
                        zfb.d0(ndbVar2.getContext(), ndbVar2.K0);
                        return;
                    }
                    zfb v = zfb.v(ndbVar2.a, false);
                    g60 g60Var = new g60(ndbVar2, j6, j4, cxcVar, (byte) 15);
                    v.e = false;
                    v.n(g60Var, false, true);
                    v.e = true;
                    return;
                } else {
                    cxcVar.a(tL_error2);
                    ndbVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public tab(ndb ndbVar, TLObject tLObject, long j, long j2, cxc cxcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = ndbVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = cxcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
