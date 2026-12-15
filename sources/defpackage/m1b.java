package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class m1b implements cnc {
    public final byte a;
    public final v4b b;
    public final e28[] c;
    public final TL_stars.TL_starGiftUnique d;

    public m1b(v4b v4bVar, e28[] e28VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = e28VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        e28[] e28VarArr = this.c;
        v4b v4bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                e28VarArr[0].dismiss();
                Context context = v4bVar.getContext();
                int i = v4bVar.a;
                long longValue = l.longValue();
                cyb cybVar = v4bVar.H0;
                o61 o61Var = v4bVar.b2;
                Objects.requireNonNull(o61Var);
                ob7 ob7Var = new ob7(o61Var, (byte) 8);
                m41 j = v4bVar.j();
                d1b d1bVar = new d1b(v4bVar, (byte) 10);
                HashMap hashMap = y18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String j2 = y18.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    y18.s(context, i, updatestargiftonchainprice, bool, cybVar, ob7Var, j, new n18(longValue, tL_starGiftUnique, context, i, cybVar, j2, d1bVar), null);
                    return;
                }
                return;
            default:
                e28VarArr[0].dismiss();
                Context context2 = v4bVar.getContext();
                int i2 = v4bVar.a;
                long longValue2 = l.longValue();
                cyb cybVar2 = v4bVar.H0;
                o61 o61Var2 = v4bVar.b2;
                Objects.requireNonNull(o61Var2);
                ob7 ob7Var2 = new ob7(o61Var2, (byte) 8);
                m41 j3 = v4bVar.j();
                d1b d1bVar2 = new d1b(v4bVar, (byte) 11);
                HashMap hashMap2 = y18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    y18.s(context2, i2, updatestargiftonchainprice2, Boolean.TRUE, cybVar2, ob7Var2, j3, new n18(tL_starGiftUnique2, longValue2, context2, i2, cybVar2, y18.j(tL_starGiftUnique2), d1bVar2), null);
                    return;
                }
                return;
        }
    }
}
