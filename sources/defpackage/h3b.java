package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftOnchainPrice;
public final class h3b implements cqc {
    public final byte a;
    public final o6b b;
    public final r38[] c;
    public final TL_stars.TL_starGiftUnique d;

    public h3b(o6b o6bVar, r38[] r38VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = r38VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        r38[] r38VarArr = this.c;
        o6b o6bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                r38VarArr[0].dismiss();
                Context context = o6bVar.getContext();
                int i = o6bVar.a;
                long longValue = l.longValue();
                k0c k0cVar = o6bVar.H0;
                l61 l61Var = o6bVar.b2;
                Objects.requireNonNull(l61Var);
                qc7 qc7Var = new qc7(l61Var, (byte) 8);
                j41 j = o6bVar.j();
                y2b y2bVar = new y2b(o6bVar, (byte) 11);
                HashMap hashMap = l38.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TLMethod_payments_updateStarGiftOnchainPrice tLMethod_payments_updateStarGiftOnchainPrice = new TLMethod_payments_updateStarGiftOnchainPrice();
                    tLMethod_payments_updateStarGiftOnchainPrice.slug = tL_starGiftUnique.slug;
                    tLMethod_payments_updateStarGiftOnchainPrice.amount = longValue;
                    String j2 = l38.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    l38.s(context, i, tLMethod_payments_updateStarGiftOnchainPrice, bool, k0cVar, qc7Var, j, new a38(longValue, tL_starGiftUnique, context, i, k0cVar, j2, y2bVar), null);
                    return;
                }
                return;
            default:
                r38VarArr[0].dismiss();
                Context context2 = o6bVar.getContext();
                int i2 = o6bVar.a;
                long longValue2 = l.longValue();
                k0c k0cVar2 = o6bVar.H0;
                l61 l61Var2 = o6bVar.b2;
                Objects.requireNonNull(l61Var2);
                qc7 qc7Var2 = new qc7(l61Var2, (byte) 8);
                j41 j3 = o6bVar.j();
                y2b y2bVar2 = new y2b(o6bVar, (byte) 9);
                HashMap hashMap2 = l38.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TLMethod_payments_updateStarGiftOnchainPrice tLMethod_payments_updateStarGiftOnchainPrice2 = new TLMethod_payments_updateStarGiftOnchainPrice();
                    tLMethod_payments_updateStarGiftOnchainPrice2.slug = tL_starGiftUnique2.slug;
                    tLMethod_payments_updateStarGiftOnchainPrice2.amount = longValue2;
                    l38.s(context2, i2, tLMethod_payments_updateStarGiftOnchainPrice2, Boolean.TRUE, k0cVar2, qc7Var2, j3, new a38(tL_starGiftUnique2, longValue2, context2, i2, k0cVar2, l38.j(tL_starGiftUnique2), y2bVar2), null);
                    return;
                }
                return;
        }
    }
}
