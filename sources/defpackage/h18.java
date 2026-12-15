package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class h18 implements jmc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final rxb f;
    public final String g;
    public final Runnable h;

    public h18(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, rxb rxbVar, String str, x0b x0bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = rxbVar;
        this.g = str;
        this.h = x0bVar;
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
                x0b x0bVar = (x0b) runnable;
                u85 u85Var = (u85) obj;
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
                u85Var.h = walletonchaingiftactionchangeprice;
                u85Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                rxb rxbVar = this.f;
                r08 r08Var = new r08(context, i4, tL_starGiftUnique, rxbVar);
                String M0 = fi6.M0(2131750213, null);
                String n = s18.n(j2);
                String str = this.g;
                r08Var.b1(bm.V2(fi6.a0(null, null, 2131749584, str, n)), M0);
                String M02 = fi6.M0(2131749463, null);
                SpannableStringBuilder o = s18.o(j2);
                ctb ctbVar = r08Var.U1;
                ctbVar.g(M02, o, null, null);
                s18.c(r08Var, j2, s18.h(tL_starGiftUnique), rxbVar);
                ctbVar.g(fi6.M0(2131749468, null), s18.l(u85Var.b), null, null);
                r08Var.Y0(fi6.M0(2131750213, null));
                r08Var.l2 = 2131749543;
                r08Var.Z0(u85Var);
                r08Var.X0(new g00(x0bVar, tL_starGiftUnique, str, i4, j2, (byte) 9), new oec(tL_starGiftUnique, str, j2, (byte) 6), new f18(context, i4, rxbVar, r08Var, bool, (byte) 3));
                r08Var.show();
                return;
            default:
                x0b x0bVar2 = (x0b) runnable;
                u85 u85Var2 = (u85) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                u85Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                u85Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                rxb rxbVar2 = this.f;
                r08 r08Var2 = new r08(context2, i5, tL_starGiftUnique2, rxbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749457;
                } else {
                    i = 2131749444;
                }
                String M03 = fi6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749456;
                } else {
                    i2 = 2131749458;
                }
                int i6 = i2;
                String n2 = s18.n(j3);
                String str2 = this.g;
                r08Var2.b1(bm.V2(fi6.a0(null, null, i6, str2, n2)), M03);
                String M04 = fi6.M0(2131749463, null);
                SpannableStringBuilder o2 = s18.o(j3);
                ctb ctbVar2 = r08Var2.U1;
                ctbVar2.g(M04, o2, null, null);
                s18.c(r08Var2, j3, s18.h(tL_starGiftUnique2), rxbVar2);
                ctbVar2.g(fi6.M0(2131749468, null), s18.l(u85Var2.b), null, null);
                s18.b(r08Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749452;
                } else {
                    i3 = 2131749455;
                }
                r08Var2.a1(fi6.M0(i3, null));
                r08Var2.Y0(fi6.M0(2131749459, null));
                r08Var2.l2 = 2131749543;
                r08Var2.Z0(u85Var2);
                r08Var2.X0(new bf(x0bVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 4), new ut7(tL_starGiftUnique2, bool2, str2, (byte) 1), new f18(context2, i5, rxbVar2, r08Var2, bool2, (byte) 2));
                r08Var2.show();
                return;
        }
    }

    public h18(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, rxb rxbVar, String str, x0b x0bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = rxbVar;
        this.g = str;
        this.h = x0bVar;
    }
}
