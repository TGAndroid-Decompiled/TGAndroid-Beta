package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class tx7 implements iic {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final rtb f;
    public final String g;
    public final Runnable h;

    public tx7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, rtb rtbVar, String str, axa axaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = rtbVar;
        this.g = str;
        this.h = axaVar;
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
                axa axaVar = (axa) runnable;
                j65 j65Var = (j65) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                wj wjVar = wj.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(wjVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                j65Var.h = walletonchaingiftactionchangeprice;
                j65Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                rtb rtbVar = this.f;
                jx7 jx7Var = new jx7(context, i4, tL_starGiftUnique, rtbVar);
                String M0 = of6.M0(2131750215, null);
                String l = fy7.l(j2);
                String str = this.g;
                jx7Var.b1(ol.T2(of6.a0(null, null, 2131749606, str, l)), M0);
                String M02 = of6.M0(2131749488, null);
                SpannableStringBuilder m = fy7.m(j2);
                dpb dpbVar = jx7Var.U1;
                dpbVar.g(M02, m, null, null);
                fy7.c(jx7Var, j2, fy7.g(tL_starGiftUnique), rtbVar);
                dpbVar.g(of6.M0(2131749493, null), fy7.j(j65Var.b), null, null);
                jx7Var.Y0(of6.M0(2131750215, null));
                jx7Var.l2 = 2131749568;
                jx7Var.Z0(j65Var);
                jx7Var.X0(new uz(axaVar, tL_starGiftUnique, str, i4, j2, (byte) 10), new nac(tL_starGiftUnique, str, j2, (byte) 6), new ux7(context, i4, rtbVar, jx7Var, bool, (byte) 2));
                jx7Var.show();
                return;
            default:
                axa axaVar2 = (axa) runnable;
                j65 j65Var2 = (j65) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                j65Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                j65Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                rtb rtbVar2 = this.f;
                jx7 jx7Var2 = new jx7(context2, i5, tL_starGiftUnique2, rtbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749482;
                } else {
                    i = 2131749469;
                }
                String M03 = of6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749481;
                } else {
                    i2 = 2131749483;
                }
                int i6 = i2;
                String l2 = fy7.l(j3);
                String str2 = this.g;
                jx7Var2.b1(ol.T2(of6.a0(null, null, i6, str2, l2)), M03);
                String M04 = of6.M0(2131749488, null);
                SpannableStringBuilder m2 = fy7.m(j3);
                dpb dpbVar2 = jx7Var2.U1;
                dpbVar2.g(M04, m2, null, null);
                fy7.c(jx7Var2, j3, fy7.g(tL_starGiftUnique2), rtbVar2);
                dpbVar2.g(of6.M0(2131749493, null), fy7.j(j65Var2.b), null, null);
                fy7.b(jx7Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749477;
                } else {
                    i3 = 2131749480;
                }
                jx7Var2.a1(of6.M0(i3, null));
                jx7Var2.Y0(of6.M0(2131749484, null));
                jx7Var2.l2 = 2131749568;
                jx7Var2.Z0(j65Var2);
                jx7Var2.X0(new oe(axaVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 3), new br7(tL_starGiftUnique2, bool2, str2, (byte) 1), new ux7(context2, i5, rtbVar2, jx7Var2, bool2, (byte) 3));
                jx7Var2.show();
                return;
        }
    }

    public tx7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, rtb rtbVar, String str, axa axaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = rtbVar;
        this.g = str;
        this.h = axaVar;
    }
}
