package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class ux7 implements jic {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final stb f;
    public final String g;
    public final Runnable h;

    public ux7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, stb stbVar, String str, bxa bxaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = stbVar;
        this.g = str;
        this.h = bxaVar;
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
                bxa bxaVar = (bxa) runnable;
                l65 l65Var = (l65) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                xj xjVar = xj.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(xjVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                l65Var.h = walletonchaingiftactionchangeprice;
                l65Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                stb stbVar = this.f;
                kx7 kx7Var = new kx7(context, i4, tL_starGiftUnique, stbVar);
                String M0 = qf6.M0(2131750215, null);
                String l = gy7.l(j2);
                String str = this.g;
                kx7Var.b1(pl.U2(qf6.a0(null, null, 2131749606, str, l)), M0);
                String M02 = qf6.M0(2131749488, null);
                SpannableStringBuilder m = gy7.m(j2);
                epb epbVar = kx7Var.U1;
                epbVar.g(M02, m, null, null);
                gy7.c(kx7Var, j2, gy7.g(tL_starGiftUnique), stbVar);
                epbVar.g(qf6.M0(2131749493, null), gy7.j(l65Var.b), null, null);
                kx7Var.Y0(qf6.M0(2131750215, null));
                kx7Var.l2 = 2131749568;
                kx7Var.Z0(l65Var);
                kx7Var.X0(new vz(bxaVar, tL_starGiftUnique, str, i4, j2, (byte) 10), new oac(tL_starGiftUnique, str, j2, (byte) 6), new vx7(context, i4, stbVar, kx7Var, bool, (byte) 2));
                kx7Var.show();
                return;
            default:
                bxa bxaVar2 = (bxa) runnable;
                l65 l65Var2 = (l65) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                l65Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                l65Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                stb stbVar2 = this.f;
                kx7 kx7Var2 = new kx7(context2, i5, tL_starGiftUnique2, stbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749482;
                } else {
                    i = 2131749469;
                }
                String M03 = qf6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749481;
                } else {
                    i2 = 2131749483;
                }
                int i6 = i2;
                String l2 = gy7.l(j3);
                String str2 = this.g;
                kx7Var2.b1(pl.U2(qf6.a0(null, null, i6, str2, l2)), M03);
                String M04 = qf6.M0(2131749488, null);
                SpannableStringBuilder m2 = gy7.m(j3);
                epb epbVar2 = kx7Var2.U1;
                epbVar2.g(M04, m2, null, null);
                gy7.c(kx7Var2, j3, gy7.g(tL_starGiftUnique2), stbVar2);
                epbVar2.g(qf6.M0(2131749493, null), gy7.j(l65Var2.b), null, null);
                gy7.b(kx7Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749477;
                } else {
                    i3 = 2131749480;
                }
                kx7Var2.a1(qf6.M0(i3, null));
                kx7Var2.Y0(qf6.M0(2131749484, null));
                kx7Var2.l2 = 2131749568;
                kx7Var2.Z0(l65Var2);
                kx7Var2.X0(new pe(bxaVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 3), new cr7(tL_starGiftUnique2, bool2, str2, (byte) 1), new vx7(context2, i5, stbVar2, kx7Var2, bool2, (byte) 3));
                kx7Var2.show();
                return;
        }
    }

    public ux7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, stb stbVar, String str, bxa bxaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = stbVar;
        this.g = str;
        this.h = bxaVar;
    }
}
