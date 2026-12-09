package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class d0b implements glc {
    public final byte a;
    public final h3b b;
    public final h18[] c;
    public final TL_stars.TL_starGiftUnique d;

    public d0b(h3b h3bVar, h18[] h18VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = h18VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        h18[] h18VarArr = this.c;
        h3b h3bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                h18VarArr[0].dismiss();
                Context context = h3bVar.getContext();
                int i = h3bVar.a;
                long longValue = l.longValue();
                iwb iwbVar = h3bVar.H0;
                l61 l61Var = h3bVar.b2;
                Objects.requireNonNull(l61Var);
                io7 io7Var = new io7(l61Var, (byte) 6);
                m41 j = h3bVar.j();
                tza tzaVar = new tza(h3bVar, (byte) 9);
                HashMap hashMap = b18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String j2 = b18.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    b18.r(context, i, updatestargiftonchainprice, bool, iwbVar, io7Var, j, new p08(longValue, tL_starGiftUnique, context, i, iwbVar, j2, tzaVar));
                    return;
                }
                return;
            default:
                h18VarArr[0].dismiss();
                Context context2 = h3bVar.getContext();
                int i2 = h3bVar.a;
                long longValue2 = l.longValue();
                iwb iwbVar2 = h3bVar.H0;
                l61 l61Var2 = h3bVar.b2;
                Objects.requireNonNull(l61Var2);
                io7 io7Var2 = new io7(l61Var2, (byte) 6);
                m41 j3 = h3bVar.j();
                tza tzaVar2 = new tza(h3bVar, (byte) 10);
                HashMap hashMap2 = b18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    b18.r(context2, i2, updatestargiftonchainprice2, Boolean.TRUE, iwbVar2, io7Var2, j3, new p08(tL_starGiftUnique2, longValue2, context2, i2, iwbVar2, b18.j(tL_starGiftUnique2), tzaVar2));
                    return;
                }
                return;
        }
    }
}
