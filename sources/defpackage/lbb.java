package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lbb implements Runnable {
    public final byte a = 0;
    public final geb b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public lbb(geb gebVar, df dfVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = gebVar;
        this.n = dfVar;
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
                geb gebVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                gebVar.getClass();
                ((df) this.n).b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        gebVar.dismiss();
                        sgb.v(gebVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull c2 = kq7.w1(gebVar.a).c2(j2);
                            if (c2 != null) {
                                int max = Math.max(0, c2.stargifts_count - 1);
                                c2.stargifts_count = max;
                                if (max <= 0) {
                                    c2.flags2 &= -257;
                                }
                            }
                            sgb.v(gebVar.a, false).L();
                            sgb.v(gebVar.a, false).Q(true);
                            if (!(T instanceof wib)) {
                                wib wibVar = new wib();
                                wibVar.whenFullyVisible(new l6a(wibVar, j3, (byte) 5));
                                T.presentFragment(wibVar);
                                return;
                            }
                            x51.b0(T).I(2131624238, qo6.M0(2131750099, null), qo6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        elb elbVar = new elb(bundle);
                        bw0.g(gebVar.a).h(j, true);
                        bw0.g(gebVar.a).l(j);
                        elbVar.whenFullyVisible(new l6a(elbVar, j3, (byte) 6));
                        T.presentFragment(elbVar);
                        return;
                    } else if (tL_error != null) {
                        gebVar.j().t(x51.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        gebVar.j().t(qo6.M0(2131743328, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                geb gebVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                qhe qheVar = (qhe) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof hoc) {
                    hoc hocVar = (hoc) tLObject2;
                    kq7.w1(gebVar2.a).q4(hocVar.updates.users, false);
                    kq7.w1(gebVar2.a).j4(hocVar.updates.chats, false);
                    sgb.v(gebVar2.a, false).Q(false);
                    sgb.v(gebVar2.a, false).M(j4);
                    sgb.v(gebVar2.a, false).M(j5);
                    sgb.v(gebVar2.a, false).L();
                    qheVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            rx1 ra = rx1.ra(j4);
                            ra.whenFullyVisible(new tbb(gebVar2, ra, j4, (byte) 1));
                            T2.presentFragment(ra);
                        } else {
                            q51 I = x51.b0(T2).I(2131624029, qo6.M0(2131749763, null), an.X2(qo6.a0(null, null, 2131749764, gebVar2.r1(), dm3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new ubb(gebVar2, hocVar, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!kq7.w1(gebVar2.a).p5()) {
                        gebVar2.e2.setLoading(false);
                        sgb.d0(gebVar2.getContext(), gebVar2.K0);
                        return;
                    }
                    sgb v = sgb.v(gebVar2.a, false);
                    e60 e60Var = new e60(gebVar2, j6, j4, qheVar, (byte) 15);
                    v.e = false;
                    v.n(e60Var, false, true);
                    v.e = true;
                    return;
                } else {
                    qheVar.a(tL_error2);
                    gebVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public lbb(geb gebVar, TLObject tLObject, long j, long j2, qhe qheVar, TLRPC.TL_error tL_error, long j3) {
        this.b = gebVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = qheVar;
        this.f = tL_error;
        this.h = j3;
    }
}
