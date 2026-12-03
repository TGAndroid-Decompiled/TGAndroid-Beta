package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class s85 implements iic {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public s85(int i, c cVar, uo7 uo7Var, e95 e95Var, String str, byte[] bArr, byte[] bArr2, rtb rtbVar) {
        this.c = i;
        this.d = cVar;
        this.e = e95Var;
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
                e95 e95Var = (e95) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!e95Var.e || e95Var.d) {
                    if (sendtransfer == null) {
                        if (str == null) {
                            str = of6.M0(2131742544, null);
                        }
                        b41.c0(str);
                        e95Var.d = false;
                        if (!e95Var.f) {
                            e95Var.f = true;
                            e95Var.b.a();
                        }
                        if (!e95Var.e) {
                            e95Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendtransfer, new pc((byte) 0), new tl4(i2, cVar, this.b, bArr, bArr2, sendtransfer, e95Var));
                    return;
                }
                return;
            case 1:
                fx7 fx7Var = (fx7) obj6;
                Context context = (Context) obj5;
                rtb rtbVar = (rtb) obj4;
                b41 b41Var = (b41) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = sx7.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    sx7.c();
                    yg7.s1(i3).X3(updates, false);
                    if (fx7Var != null) {
                        fx7Var.run();
                    }
                    t31 Q = sx7.h().Q(2131623990, 36, of6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                sx7.c();
                fy7.u(context, i3, rtbVar, b41Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                rtb rtbVar2 = (rtb) obj4;
                axa axaVar = (axa) obj3;
                j65 j65Var = (j65) obj;
                Boolean bool = (Boolean) obj2;
                j65Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                j65Var.i = tL_starGiftUnique;
                int i4 = this.c;
                jx7 jx7Var = new jx7(context2, i4, tL_starGiftUnique, rtbVar2);
                String str3 = this.b;
                String a0 = of6.a0(null, null, 2131749824, str3);
                if (bool.booleanValue()) {
                    i = 2131749466;
                } else {
                    i = 2131749467;
                }
                jx7Var.b1(of6.M0(i, null), a0);
                jx7Var.U1.g(of6.M0(2131749493, null), fy7.j(j65Var.b), null, null);
                jx7Var.Y0(of6.M0(2131750385, null));
                jx7Var.l2 = 2131749568;
                jx7Var.Z0(j65Var);
                jx7Var.X0(new u76(axaVar, tL_starGiftUnique, str3, i4, (byte) 16), new t65(tL_starGiftUnique, str3, (byte) 14), new ux7(context2, i4, rtbVar2, jx7Var, bool, (byte) 1));
                jx7Var.show();
                return;
        }
    }

    public s85(String str, int i, fx7 fx7Var, Context context, rtb rtbVar, b41 b41Var) {
        this.b = str;
        this.c = i;
        this.d = fx7Var;
        this.e = context;
        this.f = rtbVar;
        this.g = b41Var;
    }

    public s85(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, rtb rtbVar, String str, axa axaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = rtbVar;
        this.b = str;
        this.g = axaVar;
    }
}
