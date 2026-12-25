package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class q88 implements vwc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final z6c f;
    public final String g;
    public final Runnable h;

    public q88(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, z6c z6cVar, String str, u9b u9bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = z6cVar;
        this.g = str;
        this.h = u9bVar;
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
                u9b u9bVar = (u9b) runnable;
                se5 se5Var = (se5) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                kl klVar = kl.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(klVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                se5Var.h = walletonchaingiftactionchangeprice;
                se5Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                z6c z6cVar = this.f;
                a88 a88Var = new a88(context, i4, tL_starGiftUnique, z6cVar);
                String M0 = uo6.M0(2131750142, null);
                String n = b98.n(j2);
                String str = this.g;
                a88Var.c1(cn.W2(uo6.a0(null, null, 2131749517, str, n)), M0);
                String M02 = uo6.M0(2131749396, null);
                SpannableStringBuilder o = b98.o(j2);
                l2c l2cVar = a88Var.X1;
                l2cVar.g(M02, o, null, null);
                b98.c(a88Var, j2, b98.h(tL_starGiftUnique), z6cVar);
                l2cVar.g(uo6.M0(2131749401, null), b98.l(se5Var.b), null, null);
                a88Var.Z0(uo6.M0(2131750142, null));
                a88Var.o2 = 2131749476;
                a88Var.a1(se5Var);
                a88Var.Y0(new m10(u9bVar, tL_starGiftUnique, str, i4, j2, (byte) 9), new moc(tL_starGiftUnique, str, j2, (byte) 6), new o88(context, i4, z6cVar, a88Var, bool, (byte) 3));
                a88Var.show();
                return;
            default:
                u9b u9bVar2 = (u9b) runnable;
                se5 se5Var2 = (se5) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                se5Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                se5Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                z6c z6cVar2 = this.f;
                a88 a88Var2 = new a88(context2, i5, tL_starGiftUnique2, z6cVar2);
                if (bool2.booleanValue()) {
                    i = 2131749390;
                } else {
                    i = 2131749377;
                }
                String M03 = uo6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749389;
                } else {
                    i2 = 2131749391;
                }
                int i6 = i2;
                String n2 = b98.n(j3);
                String str2 = this.g;
                a88Var2.c1(cn.W2(uo6.a0(null, null, i6, str2, n2)), M03);
                String M04 = uo6.M0(2131749396, null);
                SpannableStringBuilder o2 = b98.o(j3);
                l2c l2cVar2 = a88Var2.X1;
                l2cVar2.g(M04, o2, null, null);
                b98.c(a88Var2, j3, b98.h(tL_starGiftUnique2), z6cVar2);
                l2cVar2.g(uo6.M0(2131749401, null), b98.l(se5Var2.b), null, null);
                b98.b(a88Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749385;
                } else {
                    i3 = 2131749388;
                }
                a88Var2.b1(uo6.M0(i3, null));
                a88Var2.Z0(uo6.M0(2131749392, null));
                a88Var2.o2 = 2131749476;
                a88Var2.a1(se5Var2);
                a88Var2.Y0(new dg(u9bVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 4), new z08(tL_starGiftUnique2, bool2, str2, (byte) 1), new o88(context2, i5, z6cVar2, a88Var2, bool2, (byte) 2));
                a88Var2.show();
                return;
        }
    }

    public q88(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, z6c z6cVar, String str, u9b u9bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = z6cVar;
        this.g = str;
        this.h = u9bVar;
    }
}
