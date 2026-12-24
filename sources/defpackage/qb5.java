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
public final class qb5 implements vpc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public qb5(int i, c cVar, ls7 ls7Var, cc5 cc5Var, String str, byte[] bArr, byte[] bArr2, k0c k0cVar) {
        this.c = i;
        this.d = cVar;
        this.e = cc5Var;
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
                cc5 cc5Var = (cc5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
                String str = (String) obj2;
                if (!cc5Var.e || cc5Var.d) {
                    if (tLMethod_wallet_sendTransfer == null) {
                        if (str == null) {
                            str = wi6.M0(2131742374, null);
                        }
                        j41.c0(str);
                        cc5Var.d = false;
                        if (!cc5Var.f) {
                            cc5Var.f = true;
                            cc5Var.b.a();
                        }
                        if (!cc5Var.e) {
                            cc5Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_wallet_sendTransfer, new tc((byte) 0), new vm4(i2, cVar, this.b, bArr, bArr2, tLMethod_wallet_sendTransfer, cc5Var));
                    return;
                }
                return;
            case 1:
                g28 g28Var = (g28) obj6;
                Context context = (Context) obj5;
                k0c k0cVar = (k0c) obj4;
                j41 j41Var = (j41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = t28.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    t28.c();
                    pk7.u1(i3).b4(updates, false);
                    if (g28Var != null) {
                        g28Var.run();
                    }
                    b41 Q = t28.h().Q(2131623990, 36, wi6.M0(2131749493, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                t28.c();
                l38.w(context, i3, k0cVar, j41Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                k0c k0cVar2 = (k0c) obj4;
                y2b y2bVar = (y2b) obj3;
                h95 h95Var = (h95) obj;
                Boolean bool = (Boolean) obj2;
                h95Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                h95Var.i = tL_starGiftUnique;
                int i4 = this.c;
                k28 k28Var = new k28(context2, i4, tL_starGiftUnique, k0cVar2);
                String str3 = this.b;
                String a0 = wi6.a0(null, null, 2131749786, str3);
                if (bool.booleanValue()) {
                    i = 2131749404;
                } else {
                    i = 2131749405;
                }
                k28Var.c1(wi6.M0(i, null), a0);
                k28Var.U1.g(wi6.M0(2131749431, null), l38.l(h95Var.b), null, null);
                k28Var.Z0(wi6.M0(2131750346, null));
                k28Var.l2 = 2131749506;
                k28Var.a1(h95Var);
                k28Var.Y0(new cb6(y2bVar, tL_starGiftUnique, str3, i4, (byte) 16), new w85(tL_starGiftUnique, str3, (byte) 18), new y28(context2, i4, k0cVar2, k28Var, bool, (byte) 1));
                k28Var.show();
                return;
        }
    }

    public qb5(String str, int i, g28 g28Var, Context context, k0c k0cVar, j41 j41Var) {
        this.b = str;
        this.c = i;
        this.d = g28Var;
        this.e = context;
        this.f = k0cVar;
        this.g = j41Var;
    }

    public qb5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, k0c k0cVar, String str, y2b y2bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = k0cVar;
        this.b = str;
        this.g = y2bVar;
    }
}
