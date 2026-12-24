package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class n98 implements dyc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final h8c f;
    public final String g;
    public final Runnable h;

    public n98(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, h8c h8cVar, String str, tab tabVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = h8cVar;
        this.g = str;
        this.h = tabVar;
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
                tab tabVar = (tab) runnable;
                we5 we5Var = (we5) obj;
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
                we5Var.h = walletonchaingiftactionchangeprice;
                we5Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                h8c h8cVar = this.f;
                x88 x88Var = new x88(context, i4, tL_starGiftUnique, h8cVar);
                String M0 = xo6.M0(2131750143, null);
                String n = z98.n(j2);
                String str = this.g;
                x88Var.c1(cn.W2(xo6.a0(null, null, 2131749514, str, n)), M0);
                String M02 = xo6.M0(2131749393, null);
                SpannableStringBuilder o = z98.o(j2);
                r3c r3cVar = x88Var.X1;
                r3cVar.g(M02, o, null, null);
                z98.c(x88Var, j2, z98.h(tL_starGiftUnique), h8cVar);
                r3cVar.g(xo6.M0(2131749398, null), z98.l(we5Var.b), null, null);
                x88Var.Z0(xo6.M0(2131750143, null));
                x88Var.o2 = 2131749473;
                x88Var.a1(we5Var);
                x88Var.Y0(new m10(tabVar, tL_starGiftUnique, str, i4, j2, (byte) 9), new vpc(tL_starGiftUnique, str, j2, (byte) 6), new l98(context, i4, h8cVar, x88Var, bool, (byte) 3));
                x88Var.show();
                return;
            default:
                tab tabVar2 = (tab) runnable;
                we5 we5Var2 = (we5) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                we5Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                we5Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                h8c h8cVar2 = this.f;
                x88 x88Var2 = new x88(context2, i5, tL_starGiftUnique2, h8cVar2);
                if (bool2.booleanValue()) {
                    i = 2131749387;
                } else {
                    i = 2131749374;
                }
                String M03 = xo6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749386;
                } else {
                    i2 = 2131749388;
                }
                int i6 = i2;
                String n2 = z98.n(j3);
                String str2 = this.g;
                x88Var2.c1(cn.W2(xo6.a0(null, null, i6, str2, n2)), M03);
                String M04 = xo6.M0(2131749393, null);
                SpannableStringBuilder o2 = z98.o(j3);
                r3c r3cVar2 = x88Var2.X1;
                r3cVar2.g(M04, o2, null, null);
                z98.c(x88Var2, j3, z98.h(tL_starGiftUnique2), h8cVar2);
                r3cVar2.g(xo6.M0(2131749398, null), z98.l(we5Var2.b), null, null);
                z98.b(x88Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749382;
                } else {
                    i3 = 2131749385;
                }
                x88Var2.b1(xo6.M0(i3, null));
                x88Var2.Z0(xo6.M0(2131749389, null));
                x88Var2.o2 = 2131749473;
                x88Var2.a1(we5Var2);
                x88Var2.Y0(new dg(tabVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 4), new n18(tL_starGiftUnique2, bool2, str2, (byte) 1), new l98(context2, i5, h8cVar2, x88Var2, bool2, (byte) 2));
                x88Var2.show();
                return;
        }
    }

    public n98(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, h8c h8cVar, String str, tab tabVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = h8cVar;
        this.g = str;
        this.h = tabVar;
    }
}
