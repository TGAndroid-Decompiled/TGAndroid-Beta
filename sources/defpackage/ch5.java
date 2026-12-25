package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.c;
public final class ch5 implements vwc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ch5(int i, c cVar, jy7 jy7Var, oh5 oh5Var, String str, byte[] bArr, byte[] bArr2, z6c z6cVar) {
        this.c = i;
        this.d = cVar;
        this.e = oh5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                oh5 oh5Var = (oh5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
                String str = (String) obj2;
                if (!oh5Var.e || oh5Var.d) {
                    if (tLMethod_wallet_sendTransfer == null) {
                        if (str == null) {
                            str = uo6.M0(2131742346, null);
                        }
                        b61.c0(str);
                        oh5Var.d = false;
                        if (!oh5Var.f) {
                            oh5Var.f = true;
                            oh5Var.b.a();
                        }
                        if (!oh5Var.e) {
                            oh5Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_wallet_sendTransfer, new oc((byte) 0), new xr4(i2, cVar, this.b, bArr, bArr2, tLMethod_wallet_sendTransfer, oh5Var));
                    return;
                }
                return;
            case 1:
                w78 w78Var = (w78) obj6;
                Context context = (Context) obj5;
                z6c z6cVar = (z6c) obj4;
                b61 b61Var = (b61) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = j88.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    j88.c();
                    cq7.w1(i3).e4(updates, false);
                    if (w78Var != null) {
                        w78Var.run();
                    }
                    u51 Q = j88.h().Q(2131623990, 36, uo6.M0(2131749463, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                j88.c();
                b98.w(context, i3, z6cVar, b61Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                z6c z6cVar2 = (z6c) obj4;
                u9b u9bVar = (u9b) obj3;
                se5 se5Var = (se5) obj;
                Boolean bool = (Boolean) obj2;
                se5Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                se5Var.i = tL_starGiftUnique;
                int i4 = this.c;
                a88 a88Var = new a88(context2, i4, tL_starGiftUnique, z6cVar2);
                String str3 = this.b;
                String a0 = uo6.a0(null, null, 2131749752, str3);
                if (bool.booleanValue()) {
                    i = 2131749374;
                } else {
                    i = 2131749375;
                }
                a88Var.c1(uo6.M0(i, null), a0);
                a88Var.X1.g(uo6.M0(2131749401, null), b98.l(se5Var.b), null, null);
                a88Var.Z0(uo6.M0(2131750312, null));
                a88Var.o2 = 2131749476;
                a88Var.a1(se5Var);
                a88Var.Y0(new bh6(u9bVar, tL_starGiftUnique, str3, i4, (byte) 16), new fe5(tL_starGiftUnique, str3, (byte) 18), new o88(context2, i4, z6cVar2, a88Var, bool, (byte) 1));
                a88Var.show();
                return;
        }
    }

    public ch5(String str, int i, w78 w78Var, Context context, z6c z6cVar, b61 b61Var) {
        this.b = str;
        this.c = i;
        this.d = w78Var;
        this.e = context;
        this.f = z6cVar;
        this.g = b61Var;
    }

    public ch5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, z6c z6cVar, String str, u9b u9bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = z6cVar;
        this.b = str;
        this.g = u9bVar;
    }
}
