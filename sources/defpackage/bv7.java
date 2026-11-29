package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class bv7 implements kfc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final wqb f;
    public final String g;
    public final Runnable h;

    public bv7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, wqb wqbVar, String str, eua euaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = wqbVar;
        this.g = str;
        this.h = euaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                eua euaVar = (eua) runnable;
                t45 t45Var = (t45) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                pk pkVar = pk.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(pkVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                t45Var.h = walletonchaingiftactionchangeprice;
                t45Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                wqb wqbVar = this.f;
                ru7 ru7Var = new ru7(context, i4, tL_starGiftUnique, wqbVar);
                String M0 = nd6.M0(2131750191, null);
                String l = nv7.l(j2);
                String str = this.g;
                ru7Var.h1(hm.S2(nd6.a0(null, null, 2131749582, str, l)), M0);
                String M02 = nd6.M0(2131749464, null);
                SpannableStringBuilder m = nv7.m(j2);
                hmb hmbVar = ru7Var.Y1;
                hmbVar.g(M02, m, null, null);
                nv7.c(ru7Var, j2, nv7.g(tL_starGiftUnique), wqbVar);
                hmbVar.g(nd6.M0(2131749469, null), nv7.j(t45Var.b), null, null);
                ru7Var.e1(nd6.M0(2131750191, null));
                ru7Var.p2 = 2131749544;
                ru7Var.f1(t45Var);
                ru7Var.d1(new vz(euaVar, tL_starGiftUnique, str, i4, j2, (byte) 10), new q7c(tL_starGiftUnique, str, j2, (byte) 6), new cv7(context, i4, wqbVar, ru7Var, bool, (byte) 2));
                ru7Var.show();
                return;
            default:
                eua euaVar2 = (eua) runnable;
                t45 t45Var2 = (t45) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                t45Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                t45Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                wqb wqbVar2 = this.f;
                ru7 ru7Var2 = new ru7(context2, i5, tL_starGiftUnique2, wqbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749458;
                } else {
                    i = 2131749445;
                }
                String M03 = nd6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749457;
                } else {
                    i2 = 2131749459;
                }
                int i6 = i2;
                String l2 = nv7.l(j3);
                String str2 = this.g;
                ru7Var2.h1(hm.S2(nd6.a0(null, null, i6, str2, l2)), M03);
                String M04 = nd6.M0(2131749464, null);
                SpannableStringBuilder m2 = nv7.m(j3);
                hmb hmbVar2 = ru7Var2.Y1;
                hmbVar2.g(M04, m2, null, null);
                nv7.c(ru7Var2, j3, nv7.g(tL_starGiftUnique2), wqbVar2);
                hmbVar2.g(nd6.M0(2131749469, null), nv7.j(t45Var2.b), null, null);
                nv7.b(ru7Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749453;
                } else {
                    i3 = 2131749456;
                }
                ru7Var2.g1(nd6.M0(i3, null));
                ru7Var2.e1(nd6.M0(2131749460, null));
                ru7Var2.p2 = 2131749544;
                ru7Var2.f1(t45Var2);
                ru7Var2.d1(new hf(euaVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 3), new gu(tL_starGiftUnique2, bool2, str2, (byte) 29), new cv7(context2, i5, wqbVar2, ru7Var2, bool2, (byte) 3));
                ru7Var2.show();
                return;
        }
    }

    public bv7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, wqb wqbVar, String str, eua euaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = wqbVar;
        this.g = str;
        this.h = euaVar;
    }
}
