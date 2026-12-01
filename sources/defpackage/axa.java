package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class axa implements Runnable {
    public final byte a = 0;
    public final tza b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public axa(tza tzaVar, hd hdVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = tzaVar;
        this.n = hdVar;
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
                tza tzaVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                tzaVar.getClass();
                ((hd) this.n).b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        tzaVar.dismiss();
                        f2b.v(tzaVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Y1 = fg7.s1(tzaVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            f2b.v(tzaVar.a, false).L();
                            f2b.v(tzaVar.a, false).Q(true);
                            if (!(S instanceof i4b)) {
                                i4b i4bVar = new i4b();
                                i4bVar.whenFullyVisible(new kva(i4bVar, j3, (byte) 1));
                                S.presentFragment(i4bVar);
                                return;
                            }
                            p31.b0(S).I(2131624223, ue6.M0(2131750172, null), ue6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        s6b s6bVar = new s6b(bundle);
                        wt0.g(tzaVar.a).h(j, true);
                        wt0.g(tzaVar.a).l(j);
                        s6bVar.whenFullyVisible(new kva(s6bVar, j3, (byte) 2));
                        S.presentFragment(s6bVar);
                        return;
                    } else if (tL_error != null) {
                        tzaVar.j().t(p31.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        tzaVar.j().t(ue6.M0(2131743526, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                tza tzaVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                phc phcVar = (phc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    fg7.s1(tzaVar2.a).j4(tL_payments_paymentResult.updates.users, false);
                    fg7.s1(tzaVar2.a).c4(tL_payments_paymentResult.updates.chats, false);
                    f2b.v(tzaVar2.a, false).Q(false);
                    f2b.v(tzaVar2.a, false).M(j4);
                    f2b.v(tzaVar2.a, false).M(j5);
                    f2b.v(tzaVar2.a, false).L();
                    phcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            ov1 fa = ov1.fa(j4);
                            fa.whenFullyVisible(new gxa(tzaVar2, fa, j4, (byte) 1));
                            S2.presentFragment(fa);
                        } else {
                            h31 I = p31.b0(S2).I(2131624029, ue6.M0(2131749835, null), gl.T2(ue6.a0(null, null, 2131749836, tzaVar2.n1(), bh3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.c(new lxa(tzaVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!fg7.s1(tzaVar2.a).i5()) {
                        tzaVar2.b2.setLoading(false);
                        f2b.d0(tzaVar2.getContext(), tzaVar2.H0);
                        return;
                    }
                    f2b v = f2b.v(tzaVar2.a, false);
                    x30 x30Var = new x30(tzaVar2, j6, j4, phcVar, (byte) 15);
                    v.e = false;
                    v.n(x30Var, false, true);
                    v.e = true;
                    return;
                } else {
                    phcVar.a(tL_error2);
                    tzaVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public axa(tza tzaVar, TLObject tLObject, long j, long j2, phc phcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = tzaVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = phcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
