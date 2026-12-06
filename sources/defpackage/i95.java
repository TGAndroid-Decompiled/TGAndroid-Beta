package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class i95 implements fkc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public i95(int i, c cVar, mp7 mp7Var, u95 u95Var, String str, byte[] bArr, byte[] bArr2, nvb nvbVar) {
        this.c = i;
        this.d = cVar;
        this.e = u95Var;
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
                u95 u95Var = (u95) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!u95Var.e || u95Var.d) {
                    if (sendtransfer == null) {
                        if (str == null) {
                            str = fg6.M0(2131742500, null);
                        }
                        h41.c0(str);
                        u95Var.d = false;
                        if (!u95Var.f) {
                            u95Var.f = true;
                            u95Var.b.a();
                        }
                        if (!u95Var.e) {
                            u95Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendtransfer, new sc((byte) 0), new gm4(i2, cVar, this.b, bArr, bArr2, sendtransfer, u95Var));
                    return;
                }
                return;
            case 1:
                wy7 wy7Var = (wy7) obj6;
                Context context = (Context) obj5;
                nvb nvbVar = (nvb) obj4;
                h41 h41Var = (h41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = jz7.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    jz7.c();
                    qh7.s1(i3).Z3(updates, false);
                    if (wy7Var != null) {
                        wy7Var.run();
                    }
                    z31 Q = jz7.h().Q(2131623990, 36, fg6.M0(2131749556, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                jz7.c();
                wz7.v(context, i3, nvbVar, h41Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                nvb nvbVar2 = (nvb) obj4;
                yya yyaVar = (yya) obj3;
                z65 z65Var = (z65) obj;
                Boolean bool = (Boolean) obj2;
                z65Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                z65Var.i = tL_starGiftUnique;
                int i4 = this.c;
                az7 az7Var = new az7(context2, i4, tL_starGiftUnique, nvbVar2);
                String str3 = this.b;
                String a0 = fg6.a0(null, null, 2131749825, str3);
                if (bool.booleanValue()) {
                    i = 2131749467;
                } else {
                    i = 2131749468;
                }
                az7Var.b1(fg6.M0(i, null), a0);
                az7Var.U1.g(fg6.M0(2131749494, null), wz7.k(z65Var.b), null, null);
                az7Var.Y0(fg6.M0(2131750386, null));
                az7Var.l2 = 2131749569;
                az7Var.Z0(z65Var);
                az7Var.X0(new l86(yyaVar, tL_starGiftUnique, str3, i4, (byte) 17), new j75(tL_starGiftUnique, str3, (byte) 14), new lz7(context2, i4, nvbVar2, az7Var, bool, (byte) 1));
                az7Var.show();
                return;
        }
    }

    public i95(String str, int i, wy7 wy7Var, Context context, nvb nvbVar, h41 h41Var) {
        this.b = str;
        this.c = i;
        this.d = wy7Var;
        this.e = context;
        this.f = nvbVar;
        this.g = h41Var;
    }

    public i95(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, nvb nvbVar, String str, yya yyaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = nvbVar;
        this.b = str;
        this.g = yyaVar;
    }
}
