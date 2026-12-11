package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ma5 implements qkc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ma5(int i, c cVar, hq7 hq7Var, ya5 ya5Var, String str, byte[] bArr, byte[] bArr2, ewb ewbVar) {
        this.c = i;
        this.d = cVar;
        this.e = ya5Var;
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
                ya5 ya5Var = (ya5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!ya5Var.e || ya5Var.d) {
                    if (sendtransfer == null) {
                        if (str == null) {
                            str = jh6.M0(2131742477, null);
                        }
                        m41.c0(str);
                        ya5Var.d = false;
                        if (!ya5Var.f) {
                            ya5Var.f = true;
                            ya5Var.b.a();
                        }
                        if (!ya5Var.e) {
                            ya5Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendtransfer, new sc((byte) 0), new km4(i2, cVar, this.b, bArr, bArr2, sendtransfer, ya5Var));
                    return;
                }
                return;
            case 1:
                oz7 oz7Var = (oz7) obj6;
                Context context = (Context) obj5;
                ewb ewbVar = (ewb) obj4;
                m41 m41Var = (m41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = b08.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    b08.c();
                    li7.s1(i3).Z3(updates, false);
                    if (oz7Var != null) {
                        oz7Var.run();
                    }
                    e41 Q = b08.h().Q(2131623990, 36, jh6.M0(2131749539, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                b08.c();
                q08.w(context, i3, ewbVar, m41Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                ewb ewbVar2 = (ewb) obj4;
                nza nzaVar = (nza) obj3;
                e85 e85Var = (e85) obj;
                Boolean bool = (Boolean) obj2;
                e85Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                e85Var.i = tL_starGiftUnique;
                int i4 = this.c;
                sz7 sz7Var = new sz7(context2, i4, tL_starGiftUnique, ewbVar2);
                String str3 = this.b;
                String a0 = jh6.a0(null, null, 2131749827, str3);
                if (bool.booleanValue()) {
                    i = 2131749450;
                } else {
                    i = 2131749451;
                }
                sz7Var.b1(jh6.M0(i, null), a0);
                sz7Var.U1.g(jh6.M0(2131749477, null), q08.l(e85Var.b), null, null);
                sz7Var.Y0(jh6.M0(2131750387, null));
                sz7Var.l2 = 2131749552;
                sz7Var.Z0(e85Var);
                sz7Var.X0(new p96(nzaVar, tL_starGiftUnique, str3, i4, (byte) 18), new t75(tL_starGiftUnique, str3, (byte) 16), new h08(context2, i4, ewbVar2, sz7Var, bool, (byte) 0));
                sz7Var.show();
                return;
        }
    }

    public ma5(String str, int i, oz7 oz7Var, Context context, ewb ewbVar, m41 m41Var) {
        this.b = str;
        this.c = i;
        this.d = oz7Var;
        this.e = context;
        this.f = ewbVar;
        this.g = m41Var;
    }

    public ma5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, ewb ewbVar, String str, nza nzaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = ewbVar;
        this.b = str;
        this.g = nzaVar;
    }
}
