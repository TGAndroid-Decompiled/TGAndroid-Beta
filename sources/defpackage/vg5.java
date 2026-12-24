package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class vg5 implements dyc {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final TLObject g;
    public final Object h;
    public final Object i;

    public vg5(fh5 fh5Var, lg5 lg5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, String str, byte[] bArr, long j, int i) {
        this.d = fh5Var;
        this.e = lg5Var;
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
                fh5 fh5Var = (fh5) this.d;
                lg5 lg5Var = (lg5) this.e;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) this.f;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) this.g;
                String str = (String) this.h;
                byte[] bArr = (byte[]) this.i;
                long j = this.c;
                int i = this.b;
                ye5 ye5Var = (ye5) obj;
                String str2 = (String) obj2;
                fh5Var.getClass();
                if (ye5Var != null && str2 == null) {
                    ye5 b = ye5Var.b();
                    Utilities.e.b(new av0(fh5Var, tonconnectpending, tonconnectrequest, b, str, bArr, new ej2(b, lg5Var, (byte) 25), j, i));
                    return;
                }
                fh5Var.h = false;
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                lg5Var.a(null, str2);
                return;
            default:
                meb mebVar = (meb) this.d;
                abb abbVar = (abb) this.e;
                c cVar = (c) this.f;
                int i2 = this.b;
                long j2 = this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.g;
                st2 st2Var = (st2) this.h;
                n18 n18Var = (n18) this.i;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    mebVar.U0().g0(tL_error, false);
                    abbVar.run();
                    return;
                } else if (cVar.C() < stargiftdepositpayload.amount) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                    alertDialog$Builder.a.V = xo6.M0(2131742505, null);
                    alertDialog$Builder.a.X = xo6.V(null, null, 2131742504, c.t(stargiftdepositpayload.amount, false));
                    alertDialog$Builder.g(xo6.M0(2131742503, null), null);
                    alertDialog$Builder.j(xo6.M0(2131742347, null), new ri(mebVar, i2, (byte) 22));
                    alertDialog$Builder.o();
                    abbVar.run();
                    return;
                } else {
                    cVar.j(pq7.v1(i2).a2(Long.valueOf(j2)), cVar.g(tL_starGiftUnique), stargiftdepositpayload, new vh9(mebVar, abbVar, (byte) 17), new hj1(mebVar, st2Var, tL_starGiftUnique, n18Var, i2, j2));
                    return;
                }
        }
    }

    public vg5(meb mebVar, abb abbVar, c cVar, int i, long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, st2 st2Var, n18 n18Var) {
        this.d = mebVar;
        this.e = abbVar;
        this.f = cVar;
        this.b = i;
        this.c = j;
        this.g = tL_starGiftUnique;
        this.h = st2Var;
        this.i = n18Var;
    }
}
