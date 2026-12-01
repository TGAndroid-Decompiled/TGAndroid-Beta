package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dxa implements Runnable {
    public final byte a = 0;
    public final wza b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public dxa(wza wzaVar, hd hdVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = wzaVar;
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
                wza wzaVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                wzaVar.getClass();
                ((hd) this.n).b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        wzaVar.dismiss();
                        i2b.v(wzaVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Y1 = fg7.s1(wzaVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            i2b.v(wzaVar.a, false).L();
                            i2b.v(wzaVar.a, false).Q(true);
                            if (!(S instanceof l4b)) {
                                l4b l4bVar = new l4b();
                                l4bVar.whenFullyVisible(new nva(l4bVar, j3, (byte) 1));
                                S.presentFragment(l4bVar);
                                return;
                            }
                            p31.b0(S).I(2131624223, ve6.M0(2131750172, null), ve6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        v6b v6bVar = new v6b(bundle);
                        wt0.g(wzaVar.a).h(j, true);
                        wt0.g(wzaVar.a).l(j);
                        v6bVar.whenFullyVisible(new nva(v6bVar, j3, (byte) 2));
                        S.presentFragment(v6bVar);
                        return;
                    } else if (tL_error != null) {
                        wzaVar.j().t(p31.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        wzaVar.j().t(ve6.M0(2131743526, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                wza wzaVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                shc shcVar = (shc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    fg7.s1(wzaVar2.a).j4(tL_payments_paymentResult.updates.users, false);
                    fg7.s1(wzaVar2.a).c4(tL_payments_paymentResult.updates.chats, false);
                    i2b.v(wzaVar2.a, false).Q(false);
                    i2b.v(wzaVar2.a, false).M(j4);
                    i2b.v(wzaVar2.a, false).M(j5);
                    i2b.v(wzaVar2.a, false).L();
                    shcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            ov1 fa = ov1.fa(j4);
                            fa.whenFullyVisible(new jxa(wzaVar2, fa, j4, (byte) 1));
                            S2.presentFragment(fa);
                        } else {
                            h31 I = p31.b0(S2).I(2131624029, ve6.M0(2131749835, null), gl.T2(ve6.a0(null, null, 2131749836, wzaVar2.n1(), bh3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.c(new oxa(wzaVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!fg7.s1(wzaVar2.a).i5()) {
                        wzaVar2.b2.setLoading(false);
                        i2b.d0(wzaVar2.getContext(), wzaVar2.H0);
                        return;
                    }
                    i2b v = i2b.v(wzaVar2.a, false);
                    x30 x30Var = new x30(wzaVar2, j6, j4, shcVar, (byte) 15);
                    v.e = false;
                    v.n(x30Var, false, true);
                    v.e = true;
                    return;
                } else {
                    shcVar.a(tL_error2);
                    wzaVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public dxa(wza wzaVar, TLObject tLObject, long j, long j2, shc shcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = wzaVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = shcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
