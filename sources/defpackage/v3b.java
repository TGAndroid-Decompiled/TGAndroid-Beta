package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v3b implements Runnable {
    public final byte a = 0;
    public final o6b b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public v3b(o6b o6bVar, de deVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = o6bVar;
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
                o6b o6bVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                o6bVar.getClass();
                ((de) this.n).b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        o6bVar.dismiss();
                        a9b.v(o6bVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull a2 = pk7.u1(o6bVar.a).a2(j2);
                            if (a2 != null) {
                                int max = Math.max(0, a2.stargifts_count - 1);
                                a2.stargifts_count = max;
                                if (max <= 0) {
                                    a2.flags2 &= -257;
                                }
                            }
                            a9b.v(o6bVar.a, false).L();
                            a9b.v(o6bVar.a, false).Q(true);
                            if (!(T instanceof fbb)) {
                                fbb fbbVar = new fbb();
                                fbbVar.whenFullyVisible(new fr9(fbbVar, j3, (byte) 3));
                                T.presentFragment(fbbVar);
                                return;
                            }
                            j41.b0(T).I(2131624225, wi6.M0(2131750133, null), wi6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        pdb pdbVar = new pdb(bundle);
                        pu0.g(o6bVar.a).h(j, true);
                        pu0.g(o6bVar.a).l(j);
                        pdbVar.whenFullyVisible(new fr9(pdbVar, j3, (byte) 4));
                        T.presentFragment(pdbVar);
                        return;
                    } else if (tL_error != null) {
                        o6bVar.j().t(j41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        o6bVar.j().t(wi6.M0(2131743356, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                o6b o6bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                cqc cqcVar = (cqc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    pk7.u1(o6bVar2.a).m4(tL_payments_paymentResult.updates.users, false);
                    pk7.u1(o6bVar2.a).f4(tL_payments_paymentResult.updates.chats, false);
                    a9b.v(o6bVar2.a, false).Q(false);
                    a9b.v(o6bVar2.a, false).M(j4);
                    a9b.v(o6bVar2.a, false).M(j5);
                    a9b.v(o6bVar2.a, false).L();
                    cqcVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            zv1 fa = zv1.fa(j4);
                            fa.whenFullyVisible(new e4b(o6bVar2, fa, j4, (byte) 1));
                            T2.presentFragment(fa);
                        } else {
                            b41 I = j41.b0(T2).I(2131624029, wi6.M0(2131749797, null), bm.W2(wi6.a0(null, null, 2131749798, o6bVar2.r1(), qi3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new f4b(o6bVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!pk7.u1(o6bVar2.a).l5()) {
                        o6bVar2.b2.setLoading(false);
                        a9b.d0(o6bVar2.getContext(), o6bVar2.H0);
                        return;
                    }
                    a9b v = a9b.v(o6bVar2.a, false);
                    w40 w40Var = new w40(o6bVar2, j6, j4, cqcVar, (byte) 15);
                    v.e = false;
                    v.n(w40Var, false, true);
                    v.e = true;
                    return;
                } else {
                    cqcVar.a(tL_error2);
                    o6bVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public v3b(o6b o6bVar, TLObject tLObject, long j, long j2, cqc cqcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = o6bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = cqcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
