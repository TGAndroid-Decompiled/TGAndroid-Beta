package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class na5 implements zkc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public na5(int i, c cVar, uq7 uq7Var, za5 za5Var, String str, byte[] bArr, byte[] bArr2, iwb iwbVar) {
        this.c = i;
        this.d = cVar;
        this.e = za5Var;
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
                za5 za5Var = (za5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!za5Var.e || za5Var.d) {
                    if (sendtransfer == null) {
                        if (str == null) {
                            str = kh6.M0(2131742491, null);
                        }
                        m41.c0(str);
                        za5Var.d = false;
                        if (!za5Var.f) {
                            za5Var.f = true;
                            za5Var.b.a();
                        }
                        if (!za5Var.e) {
                            za5Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendtransfer, new tc((byte) 0), new km4(i2, cVar, this.b, bArr, bArr2, sendtransfer, za5Var));
                    return;
                }
                return;
            case 1:
                b08 b08Var = (b08) obj6;
                Context context = (Context) obj5;
                iwb iwbVar = (iwb) obj4;
                m41 m41Var = (m41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = o08.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    o08.c();
                    xi7.s1(i3).Z3(updates, false);
                    if (b08Var != null) {
                        b08Var.run();
                    }
                    e41 Q = o08.h().Q(2131623990, 36, kh6.M0(2131749547, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                o08.c();
                b18.v(context, i3, iwbVar, m41Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                iwb iwbVar2 = (iwb) obj4;
                tza tzaVar = (tza) obj3;
                f85 f85Var = (f85) obj;
                Boolean bool = (Boolean) obj2;
                f85Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                f85Var.i = tL_starGiftUnique;
                int i4 = this.c;
                f08 f08Var = new f08(context2, i4, tL_starGiftUnique, iwbVar2);
                String str3 = this.b;
                String a0 = kh6.a0(null, null, 2131749826, str3);
                if (bool.booleanValue()) {
                    i = 2131749458;
                } else {
                    i = 2131749459;
                }
                f08Var.b1(kh6.M0(i, null), a0);
                f08Var.U1.g(kh6.M0(2131749485, null), b18.k(f85Var.b), null, null);
                f08Var.Y0(kh6.M0(2131750386, null));
                f08Var.l2 = 2131749560;
                f08Var.Z0(f85Var);
                f08Var.X0(new r96(tzaVar, tL_starGiftUnique, str3, i4, (byte) 18), new u75(tL_starGiftUnique, str3, (byte) 15), new q08(context2, i4, iwbVar2, f08Var, bool, (byte) 1));
                f08Var.show();
                return;
        }
    }

    public na5(String str, int i, b08 b08Var, Context context, iwb iwbVar, m41 m41Var) {
        this.b = str;
        this.c = i;
        this.d = b08Var;
        this.e = context;
        this.f = iwbVar;
        this.g = m41Var;
    }

    public na5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, iwb iwbVar, String str, tza tzaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = iwbVar;
        this.b = str;
        this.g = tzaVar;
    }
}
