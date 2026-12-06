package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class kz7 implements fkc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final nvb f;
    public final String g;
    public final Runnable h;

    public kz7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, nvb nvbVar, String str, yya yyaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = nvbVar;
        this.g = str;
        this.h = yyaVar;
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
                yya yyaVar = (yya) runnable;
                z65 z65Var = (z65) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                dk dkVar = dk.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(dkVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                z65Var.h = walletonchaingiftactionchangeprice;
                z65Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                nvb nvbVar = this.f;
                az7 az7Var = new az7(context, i4, tL_starGiftUnique, nvbVar);
                String M0 = fg6.M0(2131750216, null);
                String m = wz7.m(j2);
                String str = this.g;
                az7Var.b1(ul.U2(fg6.a0(null, null, 2131749607, str, m)), M0);
                String M02 = fg6.M0(2131749489, null);
                SpannableStringBuilder n = wz7.n(j2);
                zqb zqbVar = az7Var.U1;
                zqbVar.g(M02, n, null, null);
                wz7.c(az7Var, j2, wz7.h(tL_starGiftUnique), nvbVar);
                zqbVar.g(fg6.M0(2131749494, null), wz7.k(z65Var.b), null, null);
                az7Var.Y0(fg6.M0(2131750216, null));
                az7Var.l2 = 2131749569;
                az7Var.Z0(z65Var);
                az7Var.X0(new a00(yyaVar, tL_starGiftUnique, str, i4, j2, (byte) 10), new hcc(tL_starGiftUnique, str, j2, (byte) 6), new lz7(context, i4, nvbVar, az7Var, bool, (byte) 2));
                az7Var.show();
                return;
            default:
                yya yyaVar2 = (yya) runnable;
                z65 z65Var2 = (z65) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                z65Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                z65Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                nvb nvbVar2 = this.f;
                az7 az7Var2 = new az7(context2, i5, tL_starGiftUnique2, nvbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749483;
                } else {
                    i = 2131749470;
                }
                String M03 = fg6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749482;
                } else {
                    i2 = 2131749484;
                }
                int i6 = i2;
                String m2 = wz7.m(j3);
                String str2 = this.g;
                az7Var2.b1(ul.U2(fg6.a0(null, null, i6, str2, m2)), M03);
                String M04 = fg6.M0(2131749489, null);
                SpannableStringBuilder n2 = wz7.n(j3);
                zqb zqbVar2 = az7Var2.U1;
                zqbVar2.g(M04, n2, null, null);
                wz7.c(az7Var2, j3, wz7.h(tL_starGiftUnique2), nvbVar2);
                zqbVar2.g(fg6.M0(2131749494, null), wz7.k(z65Var2.b), null, null);
                wz7.b(az7Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749478;
                } else {
                    i3 = 2131749481;
                }
                az7Var2.a1(fg6.M0(i3, null));
                az7Var2.Y0(fg6.M0(2131749485, null));
                az7Var2.l2 = 2131749569;
                az7Var2.Z0(z65Var2);
                az7Var2.X0(new ve(yyaVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 3), new ds7(tL_starGiftUnique2, bool2, str2, (byte) 1), new lz7(context2, i5, nvbVar2, az7Var2, bool2, (byte) 3));
                az7Var2.show();
                return;
        }
    }

    public kz7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, nvb nvbVar, String str, yya yyaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = nvbVar;
        this.g = str;
        this.h = yyaVar;
    }
}
