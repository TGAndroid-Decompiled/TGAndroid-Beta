package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class i98 implements jhe {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final krd f;
    public final String g;
    public final Runnable h;

    public i98(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, krd krdVar, String str, mab mabVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = krdVar;
        this.g = str;
        this.h = mabVar;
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
                mab mabVar = (mab) runnable;
                pe5 pe5Var = (pe5) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                il ilVar = il.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(ilVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                pe5Var.h = walletonchaingiftactionchangeprice;
                pe5Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                krd krdVar = this.f;
                s88 s88Var = new s88(context, i4, tL_starGiftUnique, krdVar);
                String M0 = qo6.M0(2131750142, null);
                String n = u98.n(j2);
                String str = this.g;
                s88Var.c1(an.X2(qo6.a0(null, null, 2131749517, str, n)), M0);
                String M02 = qo6.M0(2131749396, null);
                SpannableStringBuilder o = u98.o(j2);
                wmd wmdVar = s88Var.X1;
                wmdVar.g(M02, o, null, null);
                u98.c(s88Var, j2, u98.h(tL_starGiftUnique), krdVar);
                wmdVar.g(qo6.M0(2131749401, null), u98.l(pe5Var.b), null, null);
                s88Var.Z0(qo6.M0(2131750142, null));
                s88Var.o2 = 2131749476;
                s88Var.a1(pe5Var);
                s88Var.Y0(new k10(mabVar, tL_starGiftUnique, str, i4, j2, (byte) 9), new z8e(tL_starGiftUnique, str, j2, (byte) 6), new g98(context, i4, krdVar, s88Var, bool, (byte) 3));
                s88Var.show();
                return;
            default:
                mab mabVar2 = (mab) runnable;
                pe5 pe5Var2 = (pe5) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                pe5Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                pe5Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                krd krdVar2 = this.f;
                s88 s88Var2 = new s88(context2, i5, tL_starGiftUnique2, krdVar2);
                if (bool2.booleanValue()) {
                    i = 2131749390;
                } else {
                    i = 2131749377;
                }
                String M03 = qo6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749389;
                } else {
                    i2 = 2131749391;
                }
                int i6 = i2;
                String n2 = u98.n(j3);
                String str2 = this.g;
                s88Var2.c1(an.X2(qo6.a0(null, null, i6, str2, n2)), M03);
                String M04 = qo6.M0(2131749396, null);
                SpannableStringBuilder o2 = u98.o(j3);
                wmd wmdVar2 = s88Var2.X1;
                wmdVar2.g(M04, o2, null, null);
                u98.c(s88Var2, j3, u98.h(tL_starGiftUnique2), krdVar2);
                wmdVar2.g(qo6.M0(2131749401, null), u98.l(pe5Var2.b), null, null);
                u98.b(s88Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749385;
                } else {
                    i3 = 2131749388;
                }
                s88Var2.b1(qo6.M0(i3, null));
                s88Var2.Z0(qo6.M0(2131749392, null));
                s88Var2.o2 = 2131749476;
                s88Var2.a1(pe5Var2);
                s88Var2.Y0(new cg(mabVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 4), new mn7(tL_starGiftUnique2, bool2, str2, (byte) 2), new g98(context2, i5, krdVar2, s88Var2, bool2, (byte) 2));
                s88Var2.show();
                return;
        }
    }

    public i98(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, krd krdVar, String str, mab mabVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = krdVar;
        this.g = str;
        this.h = mabVar;
    }
}
