package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class g1b implements qmc {
    public final byte a;
    public final p4b b;
    public final y18[] c;
    public final TL_stars.TL_starGiftUnique d;

    public g1b(p4b p4bVar, y18[] y18VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = y18VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        y18[] y18VarArr = this.c;
        p4b p4bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                y18VarArr[0].dismiss();
                Context context = p4bVar.getContext();
                int i = p4bVar.a;
                long longValue = l.longValue();
                rxb rxbVar = p4bVar.H0;
                o61 o61Var = p4bVar.b2;
                Objects.requireNonNull(o61Var);
                lc7 lc7Var = new lc7(o61Var, (byte) 7);
                m41 j = p4bVar.j();
                x0b x0bVar = new x0b(p4bVar, (byte) 10);
                HashMap hashMap = s18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String j2 = s18.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    s18.s(context, i, updatestargiftonchainprice, bool, rxbVar, lc7Var, j, new h18(longValue, tL_starGiftUnique, context, i, rxbVar, j2, x0bVar), null);
                    return;
                }
                return;
            default:
                y18VarArr[0].dismiss();
                Context context2 = p4bVar.getContext();
                int i2 = p4bVar.a;
                long longValue2 = l.longValue();
                rxb rxbVar2 = p4bVar.H0;
                o61 o61Var2 = p4bVar.b2;
                Objects.requireNonNull(o61Var2);
                lc7 lc7Var2 = new lc7(o61Var2, (byte) 7);
                m41 j3 = p4bVar.j();
                x0b x0bVar2 = new x0b(p4bVar, (byte) 11);
                HashMap hashMap2 = s18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    s18.s(context2, i2, updatestargiftonchainprice2, Boolean.TRUE, rxbVar2, lc7Var2, j3, new h18(tL_starGiftUnique2, longValue2, context2, i2, rxbVar2, s18.j(tL_starGiftUnique2), x0bVar2), null);
                    return;
                }
                return;
        }
    }
}
