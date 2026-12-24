package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class a38 implements vpc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final k0c f;
    public final String g;
    public final Runnable h;

    public a38(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, k0c k0cVar, String str, y2b y2bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = k0cVar;
        this.g = str;
        this.h = y2bVar;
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
                y2b y2bVar = (y2b) runnable;
                h95 h95Var = (h95) obj;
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
                h95Var.h = walletonchaingiftactionchangeprice;
                h95Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                k0c k0cVar = this.f;
                k28 k28Var = new k28(context, i4, tL_starGiftUnique, k0cVar);
                String M0 = wi6.M0(2131750176, null);
                String n = l38.n(j2);
                String str = this.g;
                k28Var.c1(bm.W2(wi6.a0(null, null, 2131749547, str, n)), M0);
                String M02 = wi6.M0(2131749426, null);
                SpannableStringBuilder o = l38.o(j2);
                vvb vvbVar = k28Var.U1;
                vvbVar.g(M02, o, null, null);
                l38.c(k28Var, j2, l38.h(tL_starGiftUnique), k0cVar);
                vvbVar.g(wi6.M0(2131749431, null), l38.l(h95Var.b), null, null);
                k28Var.Z0(wi6.M0(2131750176, null));
                k28Var.l2 = 2131749506;
                k28Var.a1(h95Var);
                k28Var.Y0(new h00(y2bVar, tL_starGiftUnique, str, i4, j2, (byte) 9), new ohc(tL_starGiftUnique, str, j2, (byte) 6), new y28(context, i4, k0cVar, k28Var, bool, (byte) 3));
                k28Var.show();
                return;
            default:
                y2b y2bVar2 = (y2b) runnable;
                h95 h95Var2 = (h95) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                h95Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                h95Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                k0c k0cVar2 = this.f;
                k28 k28Var2 = new k28(context2, i5, tL_starGiftUnique2, k0cVar2);
                if (bool2.booleanValue()) {
                    i = 2131749420;
                } else {
                    i = 2131749407;
                }
                String M03 = wi6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749419;
                } else {
                    i2 = 2131749421;
                }
                int i6 = i2;
                String n2 = l38.n(j3);
                String str2 = this.g;
                k28Var2.c1(bm.W2(wi6.a0(null, null, i6, str2, n2)), M03);
                String M04 = wi6.M0(2131749426, null);
                SpannableStringBuilder o2 = l38.o(j3);
                vvb vvbVar2 = k28Var2.U1;
                vvbVar2.g(M04, o2, null, null);
                l38.c(k28Var2, j3, l38.h(tL_starGiftUnique2), k0cVar2);
                vvbVar2.g(wi6.M0(2131749431, null), l38.l(h95Var2.b), null, null);
                l38.b(k28Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749415;
                } else {
                    i3 = 2131749418;
                }
                k28Var2.b1(wi6.M0(i3, null));
                k28Var2.Z0(wi6.M0(2131749422, null));
                k28Var2.l2 = 2131749506;
                k28Var2.a1(h95Var2);
                k28Var2.Y0(new bf(y2bVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 4), new dv7(tL_starGiftUnique2, bool2, str2, (byte) 1), new y28(context2, i5, k0cVar2, k28Var2, bool2, (byte) 2));
                k28Var2.show();
                return;
        }
    }

    public a38(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, k0c k0cVar, String str, y2b y2bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = k0cVar;
        this.g = str;
        this.h = y2bVar;
    }
}
