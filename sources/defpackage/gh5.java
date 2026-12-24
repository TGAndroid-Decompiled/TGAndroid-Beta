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
public final class gh5 implements dyc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public gh5(int i, c cVar, xy7 xy7Var, sh5 sh5Var, String str, byte[] bArr, byte[] bArr2, h8c h8cVar) {
        this.c = i;
        this.d = cVar;
        this.e = sh5Var;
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
                sh5 sh5Var = (sh5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
                String str = (String) obj2;
                if (!sh5Var.e || sh5Var.d) {
                    if (tLMethod_wallet_sendTransfer == null) {
                        if (str == null) {
                            str = xo6.M0(2131742343, null);
                        }
                        d61.c0(str);
                        sh5Var.d = false;
                        if (!sh5Var.f) {
                            sh5Var.f = true;
                            sh5Var.b.a();
                        }
                        if (!sh5Var.e) {
                            sh5Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_wallet_sendTransfer, new oc((byte) 0), new zr4(i2, cVar, this.b, bArr, bArr2, tLMethod_wallet_sendTransfer, sh5Var));
                    return;
                }
                return;
            case 1:
                t88 t88Var = (t88) obj6;
                Context context = (Context) obj5;
                h8c h8cVar = (h8c) obj4;
                d61 d61Var = (d61) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = g98.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    g98.c();
                    pq7.v1(i3).d4(updates, false);
                    if (t88Var != null) {
                        t88Var.run();
                    }
                    w51 Q = g98.h().Q(2131623990, 36, xo6.M0(2131749460, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                g98.c();
                z98.w(context, i3, h8cVar, d61Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                h8c h8cVar2 = (h8c) obj4;
                tab tabVar = (tab) obj3;
                we5 we5Var = (we5) obj;
                Boolean bool = (Boolean) obj2;
                we5Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                we5Var.i = tL_starGiftUnique;
                int i4 = this.c;
                x88 x88Var = new x88(context2, i4, tL_starGiftUnique, h8cVar2);
                String str3 = this.b;
                String a0 = xo6.a0(null, null, 2131749753, str3);
                if (bool.booleanValue()) {
                    i = 2131749371;
                } else {
                    i = 2131749372;
                }
                x88Var.c1(xo6.M0(i, null), a0);
                x88Var.X1.g(xo6.M0(2131749398, null), z98.l(we5Var.b), null, null);
                x88Var.Z0(xo6.M0(2131750313, null));
                x88Var.o2 = 2131749473;
                x88Var.a1(we5Var);
                x88Var.Y0(new dh6(tabVar, tL_starGiftUnique, str3, i4, (byte) 16), new je5(tL_starGiftUnique, str3, (byte) 19), new l98(context2, i4, h8cVar2, x88Var, bool, (byte) 1));
                x88Var.show();
                return;
        }
    }

    public gh5(String str, int i, t88 t88Var, Context context, h8c h8cVar, d61 d61Var) {
        this.b = str;
        this.c = i;
        this.d = t88Var;
        this.e = context;
        this.f = h8cVar;
        this.g = d61Var;
    }

    public gh5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, h8c h8cVar, String str, tab tabVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = h8cVar;
        this.b = str;
        this.g = tabVar;
    }
}
