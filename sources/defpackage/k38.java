package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class k38 implements nbf {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final ule f;
    public final String g;
    public final Runnable h;

    public k38(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, ule uleVar, String str, f1b f1bVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = uleVar;
        this.g = str;
        this.h = f1bVar;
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
                f1b f1bVar = (f1b) runnable;
                na5 na5Var = (na5) obj;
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
                na5Var.h = walletonchaingiftactionchangeprice;
                na5Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                ule uleVar = this.f;
                u28 u28Var = new u28(context, i4, tL_starGiftUnique, uleVar);
                String M0 = fj6.M0(2131750142, null);
                String n = v38.n(j2);
                String str = this.g;
                u28Var.c1(nm.X2(fj6.a0(null, null, 2131749517, str, n)), M0);
                String M02 = fj6.M0(2131749396, null);
                SpannableStringBuilder o = v38.o(j2);
                jhe jheVar = u28Var.X1;
                jheVar.g(M02, o, null, null);
                v38.c(u28Var, j2, v38.h(tL_starGiftUnique), uleVar);
                jheVar.g(fj6.M0(2131749401, null), v38.l(na5Var.b), null, null);
                u28Var.Z0(fj6.M0(2131750142, null));
                u28Var.o2 = 2131749476;
                u28Var.a1(na5Var);
                u28Var.Y0(new v00(f1bVar, tL_starGiftUnique, str, i4, j2, (byte) 9), new i3f(tL_starGiftUnique, str, j2, (byte) 6), new i38(context, i4, uleVar, u28Var, bool, (byte) 3));
                u28Var.show();
                return;
            default:
                f1b f1bVar2 = (f1b) runnable;
                na5 na5Var2 = (na5) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                na5Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                na5Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                ule uleVar2 = this.f;
                u28 u28Var2 = new u28(context2, i5, tL_starGiftUnique2, uleVar2);
                if (bool2.booleanValue()) {
                    i = 2131749390;
                } else {
                    i = 2131749377;
                }
                String M03 = fj6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749389;
                } else {
                    i2 = 2131749391;
                }
                int i6 = i2;
                String n2 = v38.n(j3);
                String str2 = this.g;
                u28Var2.c1(nm.X2(fj6.a0(null, null, i6, str2, n2)), M03);
                String M04 = fj6.M0(2131749396, null);
                SpannableStringBuilder o2 = v38.o(j3);
                jhe jheVar2 = u28Var2.X1;
                jheVar2.g(M04, o2, null, null);
                v38.c(u28Var2, j3, v38.h(tL_starGiftUnique2), uleVar2);
                jheVar2.g(fj6.M0(2131749401, null), v38.l(na5Var2.b), null, null);
                v38.b(u28Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749385;
                } else {
                    i3 = 2131749388;
                }
                u28Var2.b1(fj6.M0(i3, null));
                u28Var2.Z0(fj6.M0(2131749392, null));
                u28Var2.o2 = 2131749476;
                u28Var2.a1(na5Var2);
                u28Var2.Y0(new tf(f1bVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 4), new wy6(tL_starGiftUnique2, bool2, str2, (byte) 4), new i38(context2, i5, uleVar2, u28Var2, bool2, (byte) 2));
                u28Var2.show();
                return;
        }
    }

    public k38(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, ule uleVar, String str, f1b f1bVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = uleVar;
        this.g = str;
        this.h = f1bVar;
    }
}
