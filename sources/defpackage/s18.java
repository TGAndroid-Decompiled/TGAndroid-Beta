package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class s18 implements w7f {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final wie f;
    public final String g;
    public final Runnable h;

    public s18(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, wie wieVar, String str, lza lzaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = wieVar;
        this.g = str;
        this.h = lzaVar;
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
                lza lzaVar = (lza) runnable;
                ma5 ma5Var = (ma5) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                vk vkVar = vk.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(vkVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                ma5Var.h = walletonchaingiftactionchangeprice;
                ma5Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                wie wieVar = this.f;
                c18 c18Var = new c18(context, i4, tL_starGiftUnique, wieVar);
                String M0 = ki6.M0(2131750142, null);
                String n = d28.n(j2);
                String str = this.g;
                c18Var.c1(nm.X2(ki6.a0(null, null, 2131749517, str, n)), M0);
                String M02 = ki6.M0(2131749396, null);
                SpannableStringBuilder o = d28.o(j2);
                nee neeVar = c18Var.X1;
                neeVar.g(M02, o, null, null);
                d28.c(c18Var, j2, d28.h(tL_starGiftUnique), wieVar);
                neeVar.g(ki6.M0(2131749401, null), d28.l(ma5Var.b), null, null);
                c18Var.Z0(ki6.M0(2131750142, null));
                c18Var.o2 = 2131749476;
                c18Var.a1(ma5Var);
                c18Var.Y0(new v00(lzaVar, tL_starGiftUnique, str, i4, j2, (byte) 9), new wze(tL_starGiftUnique, str, j2, (byte) 6), new q18(context, i4, wieVar, c18Var, bool, (byte) 3));
                c18Var.show();
                return;
            default:
                lza lzaVar2 = (lza) runnable;
                ma5 ma5Var2 = (ma5) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                ma5Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                ma5Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                wie wieVar2 = this.f;
                c18 c18Var2 = new c18(context2, i5, tL_starGiftUnique2, wieVar2);
                if (bool2.booleanValue()) {
                    i = 2131749390;
                } else {
                    i = 2131749377;
                }
                String M03 = ki6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749389;
                } else {
                    i2 = 2131749391;
                }
                int i6 = i2;
                String n2 = d28.n(j3);
                String str2 = this.g;
                c18Var2.c1(nm.X2(ki6.a0(null, null, i6, str2, n2)), M03);
                String M04 = ki6.M0(2131749396, null);
                SpannableStringBuilder o2 = d28.o(j3);
                nee neeVar2 = c18Var2.X1;
                neeVar2.g(M04, o2, null, null);
                d28.c(c18Var2, j3, d28.h(tL_starGiftUnique2), wieVar2);
                neeVar2.g(ki6.M0(2131749401, null), d28.l(ma5Var2.b), null, null);
                d28.b(c18Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749385;
                } else {
                    i3 = 2131749388;
                }
                c18Var2.b1(ki6.M0(i3, null));
                c18Var2.Z0(ki6.M0(2131749392, null));
                c18Var2.o2 = 2131749476;
                c18Var2.a1(ma5Var2);
                c18Var2.Y0(new tf(lzaVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 4), new bg7(tL_starGiftUnique2, bool2, str2, (byte) 2), new q18(context2, i5, wieVar2, c18Var2, bool2, (byte) 2));
                c18Var2.show();
                return;
        }
    }

    public s18(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, wie wieVar, String str, lza lzaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = wieVar;
        this.g = str;
        this.h = lzaVar;
    }
}
