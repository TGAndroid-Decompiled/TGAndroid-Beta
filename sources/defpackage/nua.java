package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class nua implements rfc {
    public final byte a;
    public final sxa b;
    public final uv7[] c;
    public final TL_stars.TL_starGiftUnique d;

    public nua(sxa sxaVar, uv7[] uv7VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = uv7VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        uv7[] uv7VarArr = this.c;
        sxa sxaVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                uv7VarArr[0].dismiss();
                Context context = sxaVar.getContext();
                int i = sxaVar.a;
                long longValue = l.longValue();
                wqb wqbVar = sxaVar.J0;
                c61 c61Var = sxaVar.f2;
                Objects.requireNonNull(c61Var);
                nk7 nk7Var = new nk7(c61Var, (byte) 7);
                d41 j = sxaVar.j();
                eua euaVar = new eua(sxaVar, (byte) 11);
                HashMap hashMap = nv7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String i2 = nv7.i(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    nv7.q(context, i, updatestargiftonchainprice, bool, wqbVar, nk7Var, j, new bv7(longValue, tL_starGiftUnique, context, i, wqbVar, i2, euaVar));
                    return;
                }
                return;
            default:
                uv7VarArr[0].dismiss();
                Context context2 = sxaVar.getContext();
                int i3 = sxaVar.a;
                long longValue2 = l.longValue();
                wqb wqbVar2 = sxaVar.J0;
                c61 c61Var2 = sxaVar.f2;
                Objects.requireNonNull(c61Var2);
                nk7 nk7Var2 = new nk7(c61Var2, (byte) 7);
                d41 j2 = sxaVar.j();
                eua euaVar2 = new eua(sxaVar, (byte) 9);
                HashMap hashMap2 = nv7.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    nv7.q(context2, i3, updatestargiftonchainprice2, Boolean.TRUE, wqbVar2, nk7Var2, j2, new bv7(tL_starGiftUnique2, longValue2, context2, i3, wqbVar2, nv7.i(tL_starGiftUnique2), euaVar2));
                    return;
                }
                return;
        }
    }
}
