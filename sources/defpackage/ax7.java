package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class ax7 implements ihc {
    public final byte a = 1;
    public final long b;
    public final TL_stars.TL_starGiftUnique c;
    public final Context d;
    public final int e;
    public final vsb f;
    public final String g;
    public final Runnable h;

    public ax7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, vsb vsbVar, String str, ewa ewaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = vsbVar;
        this.g = str;
        this.h = ewaVar;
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
                ewa ewaVar = (ewa) runnable;
                p55 p55Var = (p55) obj;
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
                p55Var.h = walletonchaingiftactionchangeprice;
                p55Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i4 = this.e;
                vsb vsbVar = this.f;
                qw7 qw7Var = new qw7(context, i4, tL_starGiftUnique, vsbVar);
                String M0 = ue6.M0(2131750215, null);
                String l = mx7.l(j2);
                String str = this.g;
                qw7Var.b1(gl.T2(ue6.a0(null, null, 2131749606, str, l)), M0);
                String M02 = ue6.M0(2131749488, null);
                SpannableStringBuilder m = mx7.m(j2);
                hob hobVar = qw7Var.U1;
                hobVar.g(M02, m, null, null);
                mx7.c(qw7Var, j2, mx7.g(tL_starGiftUnique), vsbVar);
                hobVar.g(ue6.M0(2131749493, null), mx7.j(p55Var.b), null, null);
                qw7Var.Y0(ue6.M0(2131750215, null));
                qw7Var.l2 = 2131749568;
                qw7Var.Z0(p55Var);
                qw7Var.X0(new hz(ewaVar, tL_starGiftUnique, str, i4, j2, (byte) 10), new p9c(tL_starGiftUnique, str, j2, (byte) 6), new bx7(context, i4, vsbVar, qw7Var, bool, (byte) 2));
                qw7Var.show();
                return;
            default:
                ewa ewaVar2 = (ewa) runnable;
                p55 p55Var2 = (p55) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                p55Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                p55Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i5 = this.e;
                vsb vsbVar2 = this.f;
                qw7 qw7Var2 = new qw7(context2, i5, tL_starGiftUnique2, vsbVar2);
                if (bool2.booleanValue()) {
                    i = 2131749482;
                } else {
                    i = 2131749469;
                }
                String M03 = ue6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749481;
                } else {
                    i2 = 2131749483;
                }
                int i6 = i2;
                String l2 = mx7.l(j3);
                String str2 = this.g;
                qw7Var2.b1(gl.T2(ue6.a0(null, null, i6, str2, l2)), M03);
                String M04 = ue6.M0(2131749488, null);
                SpannableStringBuilder m2 = mx7.m(j3);
                hob hobVar2 = qw7Var2.U1;
                hobVar2.g(M04, m2, null, null);
                mx7.c(qw7Var2, j3, mx7.g(tL_starGiftUnique2), vsbVar2);
                hobVar2.g(ue6.M0(2131749493, null), mx7.j(p55Var2.b), null, null);
                mx7.b(qw7Var2, tL_starGiftUnique2);
                if (bool2.booleanValue()) {
                    i3 = 2131749477;
                } else {
                    i3 = 2131749480;
                }
                qw7Var2.a1(ue6.M0(i3, null));
                qw7Var2.Y0(ue6.M0(2131749484, null));
                qw7Var2.l2 = 2131749568;
                qw7Var2.Z0(p55Var2);
                qw7Var2.X0(new ge(ewaVar2, tL_starGiftUnique2, bool2, str2, i5, j3, (byte) 3), new iq7(tL_starGiftUnique2, bool2, str2, (byte) 1), new bx7(context2, i5, vsbVar2, qw7Var2, bool2, (byte) 3));
                qw7Var2.show();
                return;
        }
    }

    public ax7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, vsb vsbVar, String str, ewa ewaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = vsbVar;
        this.g = str;
        this.h = ewaVar;
    }
}
