package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class p08 implements zkc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final iwb f;
    public final String g;
    public final Runnable h;

    public p08(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, iwb iwbVar, String str, tza tzaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = iwbVar;
        this.g = str;
        this.h = tzaVar;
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
                tza tzaVar = (tza) runnable;
                f85 f85Var = (f85) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                jk jkVar = jk.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(jkVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                f85Var.h = walletonchaingiftactionchangeprice;
                f85Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                iwb iwbVar = this.f;
                f08 f08Var = new f08(context, i4, tL_starGiftUnique, iwbVar);
                String M0 = kh6.M0(2131750216, null);
                String m = b18.m(j2);
                String str = this.g;
                f08Var.b1(bm.V2(kh6.a0(null, null, 2131749598, str, m)), M0);
                String M02 = kh6.M0(2131749480, null);
                SpannableStringBuilder n = b18.n(j2);
                urb urbVar = f08Var.U1;
                urbVar.g(M02, n, null, null);
                b18.c(f08Var, j2, b18.h(tL_starGiftUnique), iwbVar);
                urbVar.g(kh6.M0(2131749485, null), b18.k(f85Var.b), null, null);
                f08Var.Y0(kh6.M0(2131750216, null));
                f08Var.l2 = 2131749560;
                f08Var.Z0(f85Var);
                f08Var.X0(new g00(tzaVar, tL_starGiftUnique, str, i4, j2, (byte) 10), new bdc(tL_starGiftUnique, str, j2, (byte) 6), new q08(context, i4, iwbVar, f08Var, bool, (byte) 2));
                f08Var.show();
                return;
            default:
                tza tzaVar2 = (tza) runnable;
                f85 f85Var2 = (f85) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                f85Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                f85Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                iwb iwbVar2 = this.f;
                f08 f08Var2 = new f08(context2, i5, tL_starGiftUnique2, iwbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749474;
                } else {
                    i = 2131749461;
                }
                String M03 = kh6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749473;
                } else {
                    i2 = 2131749475;
                }
                int i6 = i2;
                String m2 = b18.m(j3);
                String str2 = this.g;
                f08Var2.b1(bm.V2(kh6.a0(null, null, i6, str2, m2)), M03);
                String M04 = kh6.M0(2131749480, null);
                SpannableStringBuilder n2 = b18.n(j3);
                urb urbVar2 = f08Var2.U1;
                urbVar2.g(M04, n2, null, null);
                b18.c(f08Var2, j3, b18.h(tL_starGiftUnique2), iwbVar2);
                urbVar2.g(kh6.M0(2131749485, null), b18.k(f85Var2.b), null, null);
                b18.b(f08Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749469;
                } else {
                    i3 = 2131749472;
                }
                f08Var2.a1(kh6.M0(i3, null));
                f08Var2.Y0(kh6.M0(2131749476, null));
                f08Var2.l2 = 2131749560;
                f08Var2.Z0(f85Var2);
                f08Var2.X0(new bf(tzaVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 3), new cg7(tL_starGiftUnique2, bool2, str2, (byte) 2), new q08(context2, i5, iwbVar2, f08Var2, bool2, (byte) 3));
                f08Var2.show();
                return;
        }
    }

    public p08(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, iwb iwbVar, String str, tza tzaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = iwbVar;
        this.g = str;
        this.h = tzaVar;
    }
}
