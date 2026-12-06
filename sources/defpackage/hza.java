package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class hza implements mkc {
    public final byte a;
    public final m2b b;
    public final c08[] c;
    public final TL_stars.TL_starGiftUnique d;

    public hza(m2b m2bVar, c08[] c08VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = c08VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        c08[] c08VarArr = this.c;
        m2b m2bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                c08VarArr[0].dismiss();
                Context context = m2bVar.getContext();
                int i = m2bVar.a;
                long longValue = l.longValue();
                nvb nvbVar = m2bVar.H0;
                g61 g61Var = m2bVar.b2;
                Objects.requireNonNull(g61Var);
                cn7 cn7Var = new cn7(g61Var, (byte) 6);
                h41 j = m2bVar.j();
                yya yyaVar = new yya(m2bVar, (byte) 11);
                HashMap hashMap = wz7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String j2 = wz7.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    wz7.r(context, i, updatestargiftonchainprice, bool, nvbVar, cn7Var, j, new kz7(longValue, tL_starGiftUnique, context, i, nvbVar, j2, yyaVar));
                    return;
                }
                return;
            default:
                c08VarArr[0].dismiss();
                Context context2 = m2bVar.getContext();
                int i2 = m2bVar.a;
                long longValue2 = l.longValue();
                nvb nvbVar2 = m2bVar.H0;
                g61 g61Var2 = m2bVar.b2;
                Objects.requireNonNull(g61Var2);
                cn7 cn7Var2 = new cn7(g61Var2, (byte) 6);
                h41 j3 = m2bVar.j();
                yya yyaVar2 = new yya(m2bVar, (byte) 9);
                HashMap hashMap2 = wz7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    wz7.r(context2, i2, updatestargiftonchainprice2, Boolean.TRUE, nvbVar2, cn7Var2, j3, new kz7(tL_starGiftUnique2, longValue2, context2, i2, nvbVar2, wz7.j(tL_starGiftUnique2), yyaVar2));
                    return;
                }
                return;
        }
    }
}
