package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class rg5 implements vwc {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final TLObject g;
    public final Object h;
    public final Object i;

    public rg5(bh5 bh5Var, hg5 hg5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, String str, byte[] bArr, long j, int i) {
        this.d = bh5Var;
        this.e = hg5Var;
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
                bh5 bh5Var = (bh5) this.d;
                hg5 hg5Var = (hg5) this.e;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) this.f;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) this.g;
                String str = (String) this.h;
                byte[] bArr = (byte[]) this.i;
                long j = this.c;
                int i = this.b;
                ue5 ue5Var = (ue5) obj;
                String str2 = (String) obj2;
                bh5Var.getClass();
                if (ue5Var != null && str2 == null) {
                    ue5 b = ue5Var.b();
                    Utilities.e.b(new zu0(bh5Var, tonconnectpending, tonconnectrequest, b, str, bArr, new cj2(b, hg5Var, (byte) 25), j, i));
                    return;
                }
                bh5Var.h = false;
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                hg5Var.a(null, str2);
                return;
            default:
                ndb ndbVar = (ndb) this.d;
                xab xabVar = (xab) this.e;
                c cVar = (c) this.f;
                int i2 = this.b;
                long j2 = this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.g;
                qt2 qt2Var = (qt2) this.h;
                z08 z08Var = (z08) this.i;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    ndbVar.U0().g0(tL_error, false);
                    xabVar.run();
                    return;
                } else if (cVar.C() < stargiftdepositpayload.amount) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
                    alertDialog$Builder.a.V = uo6.M0(2131742508, null);
                    alertDialog$Builder.a.X = uo6.V(null, null, 2131742507, c.t(stargiftdepositpayload.amount, false));
                    alertDialog$Builder.g(uo6.M0(2131742506, null), null);
                    alertDialog$Builder.j(uo6.M0(2131742350, null), new ri(ndbVar, i2, (byte) 22));
                    alertDialog$Builder.o();
                    xabVar.run();
                    return;
                } else {
                    cVar.j(cq7.w1(i2).b2(Long.valueOf(j2)), cVar.g(tL_starGiftUnique), stargiftdepositpayload, new ut9(ndbVar, xabVar, (byte) 16), new fj1(ndbVar, qt2Var, tL_starGiftUnique, z08Var, i2, j2));
                    return;
                }
        }
    }

    public rg5(ndb ndbVar, xab xabVar, c cVar, int i, long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, qt2 qt2Var, z08 z08Var) {
        this.d = ndbVar;
        this.e = xabVar;
        this.f = cVar;
        this.b = i;
        this.c = j;
        this.g = tL_starGiftUnique;
        this.h = qt2Var;
        this.i = z08Var;
    }
}
