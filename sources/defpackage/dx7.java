package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class dx7 implements lhc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final ysb f;
    public final String g;
    public final Runnable h;

    public dx7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, ysb ysbVar, String str, hwa hwaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = ysbVar;
        this.g = str;
        this.h = hwaVar;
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
                hwa hwaVar = (hwa) runnable;
                q55 q55Var = (q55) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                oj ojVar = oj.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(ojVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                q55Var.h = walletonchaingiftactionchangeprice;
                q55Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                ysb ysbVar = this.f;
                tw7 tw7Var = new tw7(context, i4, tL_starGiftUnique, ysbVar);
                String M0 = ve6.M0(2131750215, null);
                String l = px7.l(j2);
                String str = this.g;
                tw7Var.b1(gl.T2(ve6.a0(null, null, 2131749606, str, l)), M0);
                String M02 = ve6.M0(2131749488, null);
                SpannableStringBuilder m = px7.m(j2);
                kob kobVar = tw7Var.U1;
                kobVar.g(M02, m, null, null);
                px7.c(tw7Var, j2, px7.g(tL_starGiftUnique), ysbVar);
                kobVar.g(ve6.M0(2131749493, null), px7.j(q55Var.b), null, null);
                tw7Var.Y0(ve6.M0(2131750215, null));
                tw7Var.l2 = 2131749568;
                tw7Var.Z0(q55Var);
                tw7Var.X0(new hz(hwaVar, tL_starGiftUnique, str, i4, j2, (byte) 10), new s9c(tL_starGiftUnique, str, j2, (byte) 6), new ex7(context, i4, ysbVar, tw7Var, bool, (byte) 2));
                tw7Var.show();
                return;
            default:
                hwa hwaVar2 = (hwa) runnable;
                q55 q55Var2 = (q55) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                q55Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                q55Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                ysb ysbVar2 = this.f;
                tw7 tw7Var2 = new tw7(context2, i5, tL_starGiftUnique2, ysbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749482;
                } else {
                    i = 2131749469;
                }
                String M03 = ve6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749481;
                } else {
                    i2 = 2131749483;
                }
                int i6 = i2;
                String l2 = px7.l(j3);
                String str2 = this.g;
                tw7Var2.b1(gl.T2(ve6.a0(null, null, i6, str2, l2)), M03);
                String M04 = ve6.M0(2131749488, null);
                SpannableStringBuilder m2 = px7.m(j3);
                kob kobVar2 = tw7Var2.U1;
                kobVar2.g(M04, m2, null, null);
                px7.c(tw7Var2, j3, px7.g(tL_starGiftUnique2), ysbVar2);
                kobVar2.g(ve6.M0(2131749493, null), px7.j(q55Var2.b), null, null);
                px7.b(tw7Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749477;
                } else {
                    i3 = 2131749480;
                }
                tw7Var2.a1(ve6.M0(i3, null));
                tw7Var2.Y0(ve6.M0(2131749484, null));
                tw7Var2.l2 = 2131749568;
                tw7Var2.Z0(q55Var2);
                tw7Var2.X0(new ge(hwaVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 3), new lq7(tL_starGiftUnique2, bool2, str2, (byte) 1), new ex7(context2, i5, ysbVar2, tw7Var2, bool2, (byte) 3));
                tw7Var2.show();
                return;
        }
    }

    public dx7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, ysb ysbVar, String str, hwa hwaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = ysbVar;
        this.g = str;
        this.h = hwaVar;
    }
}
