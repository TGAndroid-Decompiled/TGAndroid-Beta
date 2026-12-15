package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class db5 implements jmc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public db5(int i, c cVar, dr7 dr7Var, qb5 qb5Var, String str, byte[] bArr, byte[] bArr2, rxb rxbVar) {
        this.c = i;
        this.d = cVar;
        this.e = qb5Var;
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
                qb5 qb5Var = (qb5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!qb5Var.e || qb5Var.d) {
                    if (sendtransfer == null) {
                        if (str == null) {
                            str = fi6.M0(2131742457, null);
                        }
                        m41.c0(str);
                        qb5Var.d = false;
                        if (!qb5Var.f) {
                            qb5Var.f = true;
                            qb5Var.b.a();
                        }
                        if (!qb5Var.e) {
                            qb5Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendtransfer, new tc((byte) 0), new ym4(i2, cVar, this.b, bArr, bArr2, sendtransfer, qb5Var));
                    return;
                }
                return;
            case 1:
                n08 n08Var = (n08) obj6;
                Context context = (Context) obj5;
                rxb rxbVar = (rxb) obj4;
                m41 m41Var = (m41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = a18.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    a18.c();
                    ij7.s1(i3).Z3(updates, false);
                    if (n08Var != null) {
                        n08Var.run();
                    }
                    e41 Q = a18.h().Q(2131623990, 36, fi6.M0(2131749530, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                a18.c();
                s18.w(context, i3, rxbVar, m41Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                rxb rxbVar2 = (rxb) obj4;
                x0b x0bVar = (x0b) obj3;
                u85 u85Var = (u85) obj;
                Boolean bool = (Boolean) obj2;
                u85Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                u85Var.i = tL_starGiftUnique;
                int i4 = this.c;
                r08 r08Var = new r08(context2, i4, tL_starGiftUnique, rxbVar2);
                String str3 = this.b;
                String a0 = fi6.a0(null, null, 2131749823, str3);
                if (bool.booleanValue()) {
                    i = 2131749441;
                } else {
                    i = 2131749442;
                }
                r08Var.b1(fi6.M0(i, null), a0);
                r08Var.U1.g(fi6.M0(2131749468, null), s18.l(u85Var.b), null, null);
                r08Var.Y0(fi6.M0(2131750383, null));
                r08Var.l2 = 2131749543;
                r08Var.Z0(u85Var);
                r08Var.X0(new la6(x0bVar, tL_starGiftUnique, str3, i4, (byte) 18), new j85(tL_starGiftUnique, str3, (byte) 16), new f18(context2, i4, rxbVar2, r08Var, bool, (byte) 1));
                r08Var.show();
                return;
        }
    }

    public db5(String str, int i, n08 n08Var, Context context, rxb rxbVar, m41 m41Var) {
        this.b = str;
        this.c = i;
        this.d = n08Var;
        this.e = context;
        this.f = rxbVar;
        this.g = m41Var;
    }

    public db5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, rxb rxbVar, String str, x0b x0bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = rxbVar;
        this.b = str;
        this.g = x0bVar;
    }
}
