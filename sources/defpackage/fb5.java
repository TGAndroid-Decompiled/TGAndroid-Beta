package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class fb5 implements qmc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public fb5(int i, c cVar, gr7 gr7Var, sb5 sb5Var, String str, byte[] bArr, byte[] bArr2, yxb yxbVar) {
        this.c = i;
        this.d = cVar;
        this.e = sb5Var;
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
                sb5 sb5Var = (sb5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!sb5Var.e || sb5Var.d) {
                    if (sendtransfer == null) {
                        if (str == null) {
                            str = hi6.M0(2131742457, null);
                        }
                        m41.c0(str);
                        sb5Var.d = false;
                        if (!sb5Var.f) {
                            sb5Var.f = true;
                            sb5Var.b.a();
                        }
                        if (!sb5Var.e) {
                            sb5Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendtransfer, new tc((byte) 0), new an4(i2, cVar, this.b, bArr, bArr2, sendtransfer, sb5Var));
                    return;
                }
                return;
            case 1:
                q08 q08Var = (q08) obj6;
                Context context = (Context) obj5;
                yxb yxbVar = (yxb) obj4;
                m41 m41Var = (m41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = d18.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    d18.c();
                    lj7.s1(i3).Z3(updates, false);
                    if (q08Var != null) {
                        q08Var.run();
                    }
                    e41 Q = d18.h().Q(2131623990, 36, hi6.M0(2131749530, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                d18.c();
                v18.w(context, i3, yxbVar, m41Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                yxb yxbVar2 = (yxb) obj4;
                a1b a1bVar = (a1b) obj3;
                w85 w85Var = (w85) obj;
                Boolean bool = (Boolean) obj2;
                w85Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                w85Var.i = tL_starGiftUnique;
                int i4 = this.c;
                u08 u08Var = new u08(context2, i4, tL_starGiftUnique, yxbVar2);
                String str3 = this.b;
                String a0 = hi6.a0(null, null, 2131749823, str3);
                if (bool.booleanValue()) {
                    i = 2131749441;
                } else {
                    i = 2131749442;
                }
                u08Var.b1(hi6.M0(i, null), a0);
                u08Var.U1.g(hi6.M0(2131749468, null), v18.l(w85Var.b), null, null);
                u08Var.Y0(hi6.M0(2131750383, null));
                u08Var.l2 = 2131749543;
                u08Var.Z0(w85Var);
                u08Var.X0(new na6(a1bVar, tL_starGiftUnique, str3, i4, (byte) 18), new l85(tL_starGiftUnique, str3, (byte) 16), new i18(context2, i4, yxbVar2, u08Var, bool, (byte) 1));
                u08Var.show();
                return;
        }
    }

    public fb5(String str, int i, q08 q08Var, Context context, yxb yxbVar, m41 m41Var) {
        this.b = str;
        this.c = i;
        this.d = q08Var;
        this.e = context;
        this.f = yxbVar;
        this.g = m41Var;
    }

    public fb5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, yxb yxbVar, String str, a1b a1bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = yxbVar;
        this.b = str;
        this.g = a1bVar;
    }
}
