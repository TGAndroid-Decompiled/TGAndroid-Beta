package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftOnchainPrice;
public final class ebb implements kyc {
    public final byte a;
    public final meb b;
    public final fa8[] c;
    public final TL_stars.TL_starGiftUnique d;

    public ebb(meb mebVar, fa8[] fa8VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = fa8VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        fa8[] fa8VarArr = this.c;
        meb mebVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                fa8VarArr[0].dismiss();
                Context context = mebVar.getContext();
                int i = mebVar.a;
                long longValue = l.longValue();
                h8c h8cVar = mebVar.K0;
                f81 f81Var = mebVar.e2;
                Objects.requireNonNull(f81Var);
                sj7 sj7Var = new sj7(f81Var, (byte) 7);
                d61 j = mebVar.j();
                tab tabVar = new tab(mebVar, (byte) 11);
                HashMap hashMap = z98.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TLMethod_payments_updateStarGiftOnchainPrice tLMethod_payments_updateStarGiftOnchainPrice = new TLMethod_payments_updateStarGiftOnchainPrice();
                    tLMethod_payments_updateStarGiftOnchainPrice.slug = tL_starGiftUnique.slug;
                    tLMethod_payments_updateStarGiftOnchainPrice.amount = longValue;
                    String j2 = z98.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    z98.s(context, i, tLMethod_payments_updateStarGiftOnchainPrice, bool, h8cVar, sj7Var, j, new n98(longValue, tL_starGiftUnique, context, i, h8cVar, j2, tabVar), null);
                    return;
                }
                return;
            default:
                fa8VarArr[0].dismiss();
                Context context2 = mebVar.getContext();
                int i2 = mebVar.a;
                long longValue2 = l.longValue();
                h8c h8cVar2 = mebVar.K0;
                f81 f81Var2 = mebVar.e2;
                Objects.requireNonNull(f81Var2);
                sj7 sj7Var2 = new sj7(f81Var2, (byte) 7);
                d61 j3 = mebVar.j();
                tab tabVar2 = new tab(mebVar, (byte) 9);
                HashMap hashMap2 = z98.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TLMethod_payments_updateStarGiftOnchainPrice tLMethod_payments_updateStarGiftOnchainPrice2 = new TLMethod_payments_updateStarGiftOnchainPrice();
                    tLMethod_payments_updateStarGiftOnchainPrice2.slug = tL_starGiftUnique2.slug;
                    tLMethod_payments_updateStarGiftOnchainPrice2.amount = longValue2;
                    z98.s(context2, i2, tLMethod_payments_updateStarGiftOnchainPrice2, Boolean.TRUE, h8cVar2, sj7Var2, j3, new n98(tL_starGiftUnique2, longValue2, context2, i2, h8cVar2, z98.j(tL_starGiftUnique2), tabVar2), null);
                    return;
                }
                return;
        }
    }
}
