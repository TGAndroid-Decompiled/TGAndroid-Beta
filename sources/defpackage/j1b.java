package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class j1b implements xmc {
    public final byte a;
    public final s4b b;
    public final b28[] c;
    public final TL_stars.TL_starGiftUnique d;

    public j1b(s4b s4bVar, b28[] b28VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = b28VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        b28[] b28VarArr = this.c;
        s4b s4bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                b28VarArr[0].dismiss();
                Context context = s4bVar.getContext();
                int i = s4bVar.a;
                long longValue = l.longValue();
                yxb yxbVar = s4bVar.H0;
                o61 o61Var = s4bVar.b2;
                Objects.requireNonNull(o61Var);
                lb7 lb7Var = new lb7(o61Var, (byte) 8);
                m41 j = s4bVar.j();
                a1b a1bVar = new a1b(s4bVar, (byte) 10);
                HashMap hashMap = v18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String j2 = v18.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    v18.s(context, i, updatestargiftonchainprice, bool, yxbVar, lb7Var, j, new k18(longValue, tL_starGiftUnique, context, i, yxbVar, j2, a1bVar), null);
                    return;
                }
                return;
            default:
                b28VarArr[0].dismiss();
                Context context2 = s4bVar.getContext();
                int i2 = s4bVar.a;
                long longValue2 = l.longValue();
                yxb yxbVar2 = s4bVar.H0;
                o61 o61Var2 = s4bVar.b2;
                Objects.requireNonNull(o61Var2);
                lb7 lb7Var2 = new lb7(o61Var2, (byte) 8);
                m41 j3 = s4bVar.j();
                a1b a1bVar2 = new a1b(s4bVar, (byte) 11);
                HashMap hashMap2 = v18.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    v18.s(context2, i2, updatestargiftonchainprice2, Boolean.TRUE, yxbVar2, lb7Var2, j3, new k18(tL_starGiftUnique2, longValue2, context2, i2, yxbVar2, v18.j(tL_starGiftUnique2), a1bVar2), null);
                    return;
                }
                return;
        }
    }
}
