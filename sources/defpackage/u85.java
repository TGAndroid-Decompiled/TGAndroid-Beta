package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class u85 implements jic {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public u85(int i, c cVar, vo7 vo7Var, g95 g95Var, String str, byte[] bArr, byte[] bArr2, stb stbVar) {
        this.c = i;
        this.d = cVar;
        this.e = g95Var;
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
                g95 g95Var = (g95) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!g95Var.e || g95Var.d) {
                    if (sendtransfer == null) {
                        if (str == null) {
                            str = qf6.M0(2131742542, null);
                        }
                        c41.c0(str);
                        g95Var.d = false;
                        if (!g95Var.f) {
                            g95Var.f = true;
                            g95Var.b.a();
                        }
                        if (!g95Var.e) {
                            g95Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendtransfer, new qc((byte) 0), new ul4(i2, cVar, this.b, bArr, bArr2, sendtransfer, g95Var));
                    return;
                }
                return;
            case 1:
                gx7 gx7Var = (gx7) obj6;
                Context context = (Context) obj5;
                stb stbVar = (stb) obj4;
                c41 c41Var = (c41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = tx7.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    tx7.c();
                    ah7.s1(i3).Z3(updates, false);
                    if (gx7Var != null) {
                        gx7Var.run();
                    }
                    u31 Q = tx7.h().Q(2131623990, 36, qf6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                tx7.c();
                gy7.u(context, i3, stbVar, c41Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                stb stbVar2 = (stb) obj4;
                bxa bxaVar = (bxa) obj3;
                l65 l65Var = (l65) obj;
                Boolean bool = (Boolean) obj2;
                l65Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                l65Var.i = tL_starGiftUnique;
                int i4 = this.c;
                kx7 kx7Var = new kx7(context2, i4, tL_starGiftUnique, stbVar2);
                String str3 = this.b;
                String a0 = qf6.a0(null, null, 2131749824, str3);
                if (bool.booleanValue()) {
                    i = 2131749466;
                } else {
                    i = 2131749467;
                }
                kx7Var.b1(qf6.M0(i, null), a0);
                kx7Var.U1.g(qf6.M0(2131749493, null), gy7.j(l65Var.b), null, null);
                kx7Var.Y0(qf6.M0(2131750385, null));
                kx7Var.l2 = 2131749568;
                kx7Var.Z0(l65Var);
                kx7Var.X0(new w76(bxaVar, tL_starGiftUnique, str3, i4, (byte) 16), new v65(tL_starGiftUnique, str3, (byte) 14), new vx7(context2, i4, stbVar2, kx7Var, bool, (byte) 1));
                kx7Var.show();
                return;
        }
    }

    public u85(String str, int i, gx7 gx7Var, Context context, stb stbVar, c41 c41Var) {
        this.b = str;
        this.c = i;
        this.d = gx7Var;
        this.e = context;
        this.f = stbVar;
        this.g = c41Var;
    }

    public u85(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, stb stbVar, String str, bxa bxaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = stbVar;
        this.b = str;
        this.g = bxaVar;
    }
}
