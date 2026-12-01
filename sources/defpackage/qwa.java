package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class qwa implements shc {
    public final byte a;
    public final wza b;
    public final wx7[] c;
    public final TL_stars.TL_starGiftUnique d;

    public qwa(wza wzaVar, wx7[] wx7VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = wx7VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        wx7[] wx7VarArr = this.c;
        wza wzaVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                wx7VarArr[0].dismiss();
                Context context = wzaVar.getContext();
                int i = wzaVar.a;
                long longValue = l.longValue();
                ysb ysbVar = wzaVar.H0;
                o51 o51Var = wzaVar.b2;
                Objects.requireNonNull(o51Var);
                vl7 vl7Var = new vl7(o51Var, (byte) 7);
                p31 j = wzaVar.j();
                hwa hwaVar = new hwa(wzaVar, (byte) 11);
                HashMap hashMap = px7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String i2 = px7.i(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    px7.q(context, i, updatestargiftonchainprice, bool, ysbVar, vl7Var, j, new dx7(longValue, tL_starGiftUnique, context, i, ysbVar, i2, hwaVar));
                    return;
                }
                return;
            default:
                wx7VarArr[0].dismiss();
                Context context2 = wzaVar.getContext();
                int i3 = wzaVar.a;
                long longValue2 = l.longValue();
                ysb ysbVar2 = wzaVar.H0;
                o51 o51Var2 = wzaVar.b2;
                Objects.requireNonNull(o51Var2);
                vl7 vl7Var2 = new vl7(o51Var2, (byte) 7);
                p31 j2 = wzaVar.j();
                hwa hwaVar2 = new hwa(wzaVar, (byte) 9);
                HashMap hashMap2 = px7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    px7.q(context2, i3, updatestargiftonchainprice2, Boolean.TRUE, ysbVar2, vl7Var2, j2, new dx7(tL_starGiftUnique2, longValue2, context2, i3, ysbVar2, px7.i(tL_starGiftUnique2), hwaVar2));
                    return;
                }
                return;
        }
    }
}
