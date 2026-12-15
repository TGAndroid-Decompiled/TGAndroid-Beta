package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class k18 implements qmc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final yxb f;
    public final String g;
    public final Runnable h;

    public k18(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, yxb yxbVar, String str, a1b a1bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = yxbVar;
        this.g = str;
        this.h = a1bVar;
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
                a1b a1bVar = (a1b) runnable;
                w85 w85Var = (w85) obj;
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
                w85Var.h = walletonchaingiftactionchangeprice;
                w85Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                yxb yxbVar = this.f;
                u08 u08Var = new u08(context, i4, tL_starGiftUnique, yxbVar);
                String M0 = hi6.M0(2131750213, null);
                String n = v18.n(j2);
                String str = this.g;
                u08Var.b1(bm.V2(hi6.a0(null, null, 2131749584, str, n)), M0);
                String M02 = hi6.M0(2131749463, null);
                SpannableStringBuilder o = v18.o(j2);
                jtb jtbVar = u08Var.U1;
                jtbVar.g(M02, o, null, null);
                v18.c(u08Var, j2, v18.h(tL_starGiftUnique), yxbVar);
                jtbVar.g(hi6.M0(2131749468, null), v18.l(w85Var.b), null, null);
                u08Var.Y0(hi6.M0(2131750213, null));
                u08Var.l2 = 2131749543;
                u08Var.Z0(w85Var);
                u08Var.X0(new g00(a1bVar, tL_starGiftUnique, str, i4, j2, (byte) 9), new vec(tL_starGiftUnique, str, j2, (byte) 6), new i18(context, i4, yxbVar, u08Var, bool, (byte) 3));
                u08Var.show();
                return;
            default:
                a1b a1bVar2 = (a1b) runnable;
                w85 w85Var2 = (w85) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                w85Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                w85Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                yxb yxbVar2 = this.f;
                u08 u08Var2 = new u08(context2, i5, tL_starGiftUnique2, yxbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749457;
                } else {
                    i = 2131749444;
                }
                String M03 = hi6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749456;
                } else {
                    i2 = 2131749458;
                }
                int i6 = i2;
                String n2 = v18.n(j3);
                String str2 = this.g;
                u08Var2.b1(bm.V2(hi6.a0(null, null, i6, str2, n2)), M03);
                String M04 = hi6.M0(2131749463, null);
                SpannableStringBuilder o2 = v18.o(j3);
                jtb jtbVar2 = u08Var2.U1;
                jtbVar2.g(M04, o2, null, null);
                v18.c(u08Var2, j3, v18.h(tL_starGiftUnique2), yxbVar2);
                jtbVar2.g(hi6.M0(2131749468, null), v18.l(w85Var2.b), null, null);
                v18.b(u08Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749452;
                } else {
                    i3 = 2131749455;
                }
                u08Var2.a1(hi6.M0(i3, null));
                u08Var2.Y0(hi6.M0(2131749459, null));
                u08Var2.l2 = 2131749543;
                u08Var2.Z0(w85Var2);
                u08Var2.X0(new bf(a1bVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 4), new xt7(tL_starGiftUnique2, bool2, str2, (byte) 1), new i18(context2, i5, yxbVar2, u08Var2, bool2, (byte) 2));
                u08Var2.show();
                return;
        }
    }

    public k18(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, yxb yxbVar, String str, a1b a1bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = yxbVar;
        this.g = str;
        this.h = a1bVar;
    }
}
