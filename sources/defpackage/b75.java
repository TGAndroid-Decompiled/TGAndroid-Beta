package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class b75 implements ggc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public b75(int i, c cVar, fn7 fn7Var, n75 n75Var, String str, byte[] bArr, byte[] bArr2, trb trbVar) {
        this.c = i;
        this.d = cVar;
        this.e = n75Var;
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
                n75 n75Var = (n75) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!n75Var.e || n75Var.d) {
                    if (sendtransfer == null) {
                        if (str == null) {
                            str = xd6.M0(2131742550, null);
                        }
                        e31.c0(str);
                        n75Var.d = false;
                        if (!n75Var.f) {
                            n75Var.f = true;
                            n75Var.b.a();
                        }
                        if (!n75Var.e) {
                            n75Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendtransfer, new ic((byte) 0), new ek4(i2, cVar, this.b, bArr, bArr2, sendtransfer, n75Var));
                    return;
                }
                return;
            case 1:
                lv7 lv7Var = (lv7) obj6;
                Context context = (Context) obj5;
                trb trbVar = (trb) obj4;
                e31 e31Var = (e31) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = yv7.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    yv7.c();
                    ef7.s1(i3).Y3(updates, false);
                    if (lv7Var != null) {
                        lv7Var.run();
                    }
                    w21 Q = yv7.h().Q(2131623990, 36, xd6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                yv7.c();
                lw7.u(context, i3, trbVar, e31Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                trb trbVar2 = (trb) obj4;
                dva dvaVar = (dva) obj3;
                s45 s45Var = (s45) obj;
                Boolean bool = (Boolean) obj2;
                s45Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                s45Var.i = tL_starGiftUnique;
                int i4 = this.c;
                pv7 pv7Var = new pv7(context2, i4, tL_starGiftUnique, trbVar2);
                String str3 = this.b;
                String a0 = xd6.a0(null, null, 2131749824, str3);
                if (bool.booleanValue()) {
                    i = 2131749466;
                } else {
                    i = 2131749467;
                }
                pv7Var.h1(xd6.M0(i, null), a0);
                pv7Var.Y1.g(xd6.M0(2131749493, null), lw7.j(s45Var.b), null, null);
                pv7Var.e1(xd6.M0(2131750385, null));
                pv7Var.p2 = 2131749568;
                pv7Var.f1(s45Var);
                pv7Var.d1(new d66(dvaVar, tL_starGiftUnique, str3, i4, (byte) 15), new c55(tL_starGiftUnique, str3, (byte) 14), new aw7(context2, i4, trbVar2, pv7Var, bool, (byte) 1));
                pv7Var.show();
                return;
        }
    }

    public b75(String str, int i, lv7 lv7Var, Context context, trb trbVar, e31 e31Var) {
        this.b = str;
        this.c = i;
        this.d = lv7Var;
        this.e = context;
        this.f = trbVar;
        this.g = e31Var;
    }

    public b75(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, trb trbVar, String str, dva dvaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = trbVar;
        this.b = str;
        this.g = dvaVar;
    }
}
