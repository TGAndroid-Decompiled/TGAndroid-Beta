package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class tc5 implements w7f {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public tc5(int i, c cVar, or7 or7Var, fd5 fd5Var, String str, byte[] bArr, byte[] bArr2, wie wieVar) {
        this.c = i;
        this.d = cVar;
        this.e = fd5Var;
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
                fd5 fd5Var = (fd5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                fce fceVar = (fce) obj;
                String str = (String) obj2;
                if (!fd5Var.e || fd5Var.d) {
                    if (fceVar == null) {
                        if (str == null) {
                            str = ki6.M0(2131742346, null);
                        }
                        u41.c0(str);
                        fd5Var.d = false;
                        if (!fd5Var.f) {
                            fd5Var.f = true;
                            fd5Var.b.a();
                        }
                        if (!fd5Var.e) {
                            fd5Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(fceVar, new lc((byte) 0), new vn4(i2, cVar, this.b, bArr, bArr2, fceVar, fd5Var));
                    return;
                }
                return;
            case 1:
                y08 y08Var = (y08) obj6;
                Context context = (Context) obj5;
                wie wieVar = (wie) obj4;
                u41 u41Var = (u41) obj3;
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = l18.c;
                String str2 = this.b;
                int i3 = this.c;
                if (ezcVar != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    l18.c();
                    gj7.w1(i3).f4(ezcVar, false);
                    if (y08Var != null) {
                        y08Var.run();
                    }
                    n41 Q = l18.h().Q(2131623990, 36, ki6.M0(2131749463, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                l18.c();
                d28.w(context, i3, wieVar, u41Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                wie wieVar2 = (wie) obj4;
                lza lzaVar = (lza) obj3;
                ma5 ma5Var = (ma5) obj;
                Boolean bool = (Boolean) obj2;
                ma5Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                ma5Var.i = tL_starGiftUnique;
                int i4 = this.c;
                c18 c18Var = new c18(context2, i4, tL_starGiftUnique, wieVar2);
                String str3 = this.b;
                String a0 = ki6.a0(null, null, 2131749752, str3);
                if (bool.booleanValue()) {
                    i = 2131749374;
                } else {
                    i = 2131749375;
                }
                c18Var.c1(ki6.M0(i, null), a0);
                c18Var.X1.g(ki6.M0(2131749401, null), d28.l(ma5Var.b), null, null);
                c18Var.Z0(ki6.M0(2131750312, null));
                c18Var.o2 = 2131749476;
                c18Var.a1(ma5Var);
                c18Var.Y0(new ua6(lzaVar, tL_starGiftUnique, str3, i4, (byte) 16), new aa5(tL_starGiftUnique, str3, (byte) 18), new q18(context2, i4, wieVar2, c18Var, bool, (byte) 1));
                c18Var.show();
                return;
        }
    }

    public tc5(String str, int i, y08 y08Var, Context context, wie wieVar, u41 u41Var) {
        this.b = str;
        this.c = i;
        this.d = y08Var;
        this.e = context;
        this.f = wieVar;
        this.g = u41Var;
    }

    public tc5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, wie wieVar, String str, lza lzaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = wieVar;
        this.b = str;
        this.g = lzaVar;
    }
}
