package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class jxa implements pic {
    public final byte a;
    public final p0b b;
    public final my7[] c;
    public final TL_stars.TL_starGiftUnique d;

    public jxa(p0b p0bVar, my7[] my7VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = my7VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        my7[] my7VarArr = this.c;
        p0b p0bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                my7VarArr[0].dismiss();
                Context context = p0bVar.getContext();
                int i = p0bVar.a;
                long longValue = l.longValue();
                rtb rtbVar = p0bVar.H0;
                a61 a61Var = p0bVar.b2;
                Objects.requireNonNull(a61Var);
                km7 km7Var = new km7(a61Var, (byte) 7);
                b41 j = p0bVar.j();
                axa axaVar = new axa(p0bVar, (byte) 11);
                HashMap hashMap = fy7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String i2 = fy7.i(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    fy7.q(context, i, updatestargiftonchainprice, bool, rtbVar, km7Var, j, new tx7(longValue, tL_starGiftUnique, context, i, rtbVar, i2, axaVar));
                    return;
                }
                return;
            default:
                my7VarArr[0].dismiss();
                Context context2 = p0bVar.getContext();
                int i3 = p0bVar.a;
                long longValue2 = l.longValue();
                rtb rtbVar2 = p0bVar.H0;
                a61 a61Var2 = p0bVar.b2;
                Objects.requireNonNull(a61Var2);
                km7 km7Var2 = new km7(a61Var2, (byte) 7);
                b41 j2 = p0bVar.j();
                axa axaVar2 = new axa(p0bVar, (byte) 9);
                HashMap hashMap2 = fy7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    fy7.q(context2, i3, updatestargiftonchainprice2, Boolean.TRUE, rtbVar2, km7Var2, j2, new tx7(tL_starGiftUnique2, longValue2, context2, i3, rtbVar2, fy7.i(tL_starGiftUnique2), axaVar2));
                    return;
                }
                return;
        }
    }
}
