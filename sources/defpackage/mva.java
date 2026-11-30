package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class mva implements ngc {
    public final byte a;
    public final sya b;
    public final sw7[] c;
    public final TL_stars.TL_starGiftUnique d;

    public mva(sya syaVar, sw7[] sw7VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = sw7VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        sw7[] sw7VarArr = this.c;
        sya syaVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                sw7VarArr[0].dismiss();
                Context context = syaVar.getContext();
                int i = syaVar.a;
                long longValue = l.longValue();
                trb trbVar = syaVar.J0;
                d51 d51Var = syaVar.f2;
                Objects.requireNonNull(d51Var);
                uk7 uk7Var = new uk7(d51Var, (byte) 7);
                e31 j = syaVar.j();
                dva dvaVar = new dva(syaVar, (byte) 11);
                HashMap hashMap = lw7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String i2 = lw7.i(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    lw7.q(context, i, updatestargiftonchainprice, bool, trbVar, uk7Var, j, new zv7(longValue, tL_starGiftUnique, context, i, trbVar, i2, dvaVar));
                    return;
                }
                return;
            default:
                sw7VarArr[0].dismiss();
                Context context2 = syaVar.getContext();
                int i3 = syaVar.a;
                long longValue2 = l.longValue();
                trb trbVar2 = syaVar.J0;
                d51 d51Var2 = syaVar.f2;
                Objects.requireNonNull(d51Var2);
                uk7 uk7Var2 = new uk7(d51Var2, (byte) 7);
                e31 j2 = syaVar.j();
                dva dvaVar2 = new dva(syaVar, (byte) 9);
                HashMap hashMap2 = lw7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    lw7.q(context2, i3, updatestargiftonchainprice2, Boolean.TRUE, trbVar2, uk7Var2, j2, new zv7(tL_starGiftUnique2, longValue2, context2, i3, trbVar2, lw7.i(tL_starGiftUnique2), dvaVar2));
                    return;
                }
                return;
        }
    }
}
