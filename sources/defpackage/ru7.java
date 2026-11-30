package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class ru7 implements zec {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final kqb f;
    public final String g;
    public final Runnable h;

    public ru7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, kqb kqbVar, String str, vta vtaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = kqbVar;
        this.g = str;
        this.h = vtaVar;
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
                vta vtaVar = (vta) runnable;
                x35 x35Var = (x35) obj;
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
                x35Var.h = walletonchaingiftactionchangeprice;
                x35Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                kqb kqbVar = this.f;
                hu7 hu7Var = new hu7(context, i4, tL_starGiftUnique, kqbVar);
                String M0 = sc6.M0(2131750215, null);
                String l = ev7.l(j2);
                String str = this.g;
                hu7Var.h1(gl.T2(sc6.a0(null, null, 2131749606, str, l)), M0);
                String M02 = sc6.M0(2131749488, null);
                SpannableStringBuilder m = ev7.m(j2);
                xlb xlbVar = hu7Var.Y1;
                xlbVar.g(M02, m, null, null);
                ev7.c(hu7Var, j2, ev7.g(tL_starGiftUnique), kqbVar);
                xlbVar.g(sc6.M0(2131749493, null), ev7.j(x35Var.b), null, null);
                hu7Var.e1(sc6.M0(2131750215, null));
                hu7Var.p2 = 2131749568;
                hu7Var.f1(x35Var);
                hu7Var.d1(new vy(vtaVar, tL_starGiftUnique, str, i4, j2, (byte) 10), new g7c(tL_starGiftUnique, str, j2, (byte) 6), new su7(context, i4, kqbVar, hu7Var, bool, (byte) 2));
                hu7Var.show();
                return;
            default:
                vta vtaVar2 = (vta) runnable;
                x35 x35Var2 = (x35) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                x35Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                x35Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                kqb kqbVar2 = this.f;
                hu7 hu7Var2 = new hu7(context2, i5, tL_starGiftUnique2, kqbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749482;
                } else {
                    i = 2131749469;
                }
                String M03 = sc6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749481;
                } else {
                    i2 = 2131749483;
                }
                int i6 = i2;
                String l2 = ev7.l(j3);
                String str2 = this.g;
                hu7Var2.h1(gl.T2(sc6.a0(null, null, i6, str2, l2)), M03);
                String M04 = sc6.M0(2131749488, null);
                SpannableStringBuilder m2 = ev7.m(j3);
                xlb xlbVar2 = hu7Var2.Y1;
                xlbVar2.g(M04, m2, null, null);
                ev7.c(hu7Var2, j3, ev7.g(tL_starGiftUnique2), kqbVar2);
                xlbVar2.g(sc6.M0(2131749493, null), ev7.j(x35Var2.b), null, null);
                ev7.b(hu7Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749477;
                } else {
                    i3 = 2131749480;
                }
                hu7Var2.g1(sc6.M0(i3, null));
                hu7Var2.e1(sc6.M0(2131749484, null));
                hu7Var2.p2 = 2131749568;
                hu7Var2.f1(x35Var2);
                hu7Var2.d1(new ge(vtaVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 3), new uu7(tL_starGiftUnique2, bool2, str2, (byte) 0), new su7(context2, i5, kqbVar2, hu7Var2, bool2, (byte) 3));
                hu7Var2.show();
                return;
        }
    }

    public ru7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, kqb kqbVar, String str, vta vtaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = kqbVar;
        this.g = str;
        this.h = vtaVar;
    }
}
