package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class nwa implements phc {
    public final byte a;
    public final tza b;
    public final tx7[] c;
    public final TL_stars.TL_starGiftUnique d;

    public nwa(tza tzaVar, tx7[] tx7VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = tx7VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        tx7[] tx7VarArr = this.c;
        tza tzaVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                tx7VarArr[0].dismiss();
                Context context = tzaVar.getContext();
                int i = tzaVar.a;
                long longValue = l.longValue();
                vsb vsbVar = tzaVar.H0;
                o51 o51Var = tzaVar.b2;
                Objects.requireNonNull(o51Var);
                ul7 ul7Var = new ul7(o51Var, (byte) 7);
                p31 j = tzaVar.j();
                ewa ewaVar = new ewa(tzaVar, (byte) 11);
                HashMap hashMap = mx7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String i2 = mx7.i(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    mx7.q(context, i, updatestargiftonchainprice, bool, vsbVar, ul7Var, j, new ax7(longValue, tL_starGiftUnique, context, i, vsbVar, i2, ewaVar));
                    return;
                }
                return;
            default:
                tx7VarArr[0].dismiss();
                Context context2 = tzaVar.getContext();
                int i3 = tzaVar.a;
                long longValue2 = l.longValue();
                vsb vsbVar2 = tzaVar.H0;
                o51 o51Var2 = tzaVar.b2;
                Objects.requireNonNull(o51Var2);
                ul7 ul7Var2 = new ul7(o51Var2, (byte) 7);
                p31 j2 = tzaVar.j();
                ewa ewaVar2 = new ewa(tzaVar, (byte) 9);
                HashMap hashMap2 = mx7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    mx7.q(context2, i3, updatestargiftonchainprice2, Boolean.TRUE, vsbVar2, ul7Var2, j2, new ax7(tL_starGiftUnique2, longValue2, context2, i3, vsbVar2, mx7.i(tL_starGiftUnique2), ewaVar2));
                    return;
                }
                return;
        }
    }
}
