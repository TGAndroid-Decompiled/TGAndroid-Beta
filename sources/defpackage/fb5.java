package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class fb5 implements vpc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final TLObject g;
    public final Object h;
    public final Object i;

    public fb5(pb5 pb5Var, ua5 ua5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, String str, byte[] bArr, long j, int i) {
        this.d = pb5Var;
        this.e = ua5Var;
        this.f = tonconnectpending;
        this.g = tonconnectrequest;
        this.h = str;
        this.i = bArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                pb5 pb5Var = (pb5) this.d;
                ua5 ua5Var = (ua5) this.e;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) this.f;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) this.g;
                String str = (String) this.h;
                byte[] bArr = (byte[]) this.i;
                long j = this.c;
                int i = this.b;
                j95 j95Var = (j95) obj;
                String str2 = (String) obj2;
                pb5Var.getClass();
                if (j95Var != null && str2 == null) {
                    j95 b = j95Var.b();
                    Utilities.e.b(new it0(pb5Var, tonconnectpending, tonconnectrequest, b, str, bArr, new xg2(b, ua5Var, (byte) 23), j, i));
                    return;
                }
                pb5Var.h = false;
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                ua5Var.a(null, str2);
                return;
            default:
                o6b o6bVar = (o6b) this.d;
                qma qmaVar = (qma) this.e;
                c cVar = (c) this.f;
                int i2 = this.b;
                long j2 = this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.g;
                ir2 ir2Var = (ir2) this.h;
                dv7 dv7Var = (dv7) this.i;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    o6bVar.U0().g0(tL_error, false);
                    qmaVar.run();
                    return;
                } else if (cVar.C() < stargiftdepositpayload.amount) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                    alertDialog$Builder.a.S = wi6.M0(2131742536, null);
                    alertDialog$Builder.a.U = wi6.V(null, null, 2131742535, c.t(stargiftdepositpayload.amount, false));
                    alertDialog$Builder.g(wi6.M0(2131742534, null), null);
                    alertDialog$Builder.j(wi6.M0(2131742378, null), new qh(o6bVar, i2, (byte) 19));
                    alertDialog$Builder.o();
                    qmaVar.run();
                    return;
                } else {
                    cVar.j(pk7.u1(i2).Z1(Long.valueOf(j2)), cVar.g(tL_starGiftUnique), stargiftdepositpayload, new co9(o6bVar, qmaVar, (byte) 16), new mh1(o6bVar, ir2Var, tL_starGiftUnique, dv7Var, i2, j2));
                    return;
                }
        }
    }

    public fb5(o6b o6bVar, qma qmaVar, c cVar, int i, long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, ir2 ir2Var, dv7 dv7Var) {
        this.d = o6bVar;
        this.e = qmaVar;
        this.f = cVar;
        this.b = i;
        this.c = j;
        this.g = tL_starGiftUnique;
        this.h = ir2Var;
        this.i = dv7Var;
    }
}
