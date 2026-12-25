package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftOnchainPrice;
public final class eab implements cxc {
    public final byte a;
    public final ndb b;
    public final h98[] c;
    public final TL_stars.TL_starGiftUnique d;

    public eab(ndb ndbVar, h98[] h98VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = h98VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        h98[] h98VarArr = this.c;
        ndb ndbVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                h98VarArr[0].dismiss();
                Context context = ndbVar.getContext();
                int i = ndbVar.a;
                long longValue = l.longValue();
                z6c z6cVar = ndbVar.K0;
                d81 d81Var = ndbVar.e2;
                Objects.requireNonNull(d81Var);
                bi7 bi7Var = new bi7(d81Var, (byte) 8);
                b61 j = ndbVar.j();
                u9b u9bVar = new u9b(ndbVar, (byte) 11);
                HashMap hashMap = b98.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TLMethod_payments_updateStarGiftOnchainPrice tLMethod_payments_updateStarGiftOnchainPrice = new TLMethod_payments_updateStarGiftOnchainPrice();
                    tLMethod_payments_updateStarGiftOnchainPrice.slug = tL_starGiftUnique.slug;
                    tLMethod_payments_updateStarGiftOnchainPrice.amount = longValue;
                    String j2 = b98.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    b98.s(context, i, tLMethod_payments_updateStarGiftOnchainPrice, bool, z6cVar, bi7Var, j, new q88(longValue, tL_starGiftUnique, context, i, z6cVar, j2, u9bVar), null);
                    return;
                }
                return;
            default:
                h98VarArr[0].dismiss();
                Context context2 = ndbVar.getContext();
                int i2 = ndbVar.a;
                long longValue2 = l.longValue();
                z6c z6cVar2 = ndbVar.K0;
                d81 d81Var2 = ndbVar.e2;
                Objects.requireNonNull(d81Var2);
                bi7 bi7Var2 = new bi7(d81Var2, (byte) 8);
                b61 j3 = ndbVar.j();
                u9b u9bVar2 = new u9b(ndbVar, (byte) 9);
                HashMap hashMap2 = b98.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TLMethod_payments_updateStarGiftOnchainPrice tLMethod_payments_updateStarGiftOnchainPrice2 = new TLMethod_payments_updateStarGiftOnchainPrice();
                    tLMethod_payments_updateStarGiftOnchainPrice2.slug = tL_starGiftUnique2.slug;
                    tLMethod_payments_updateStarGiftOnchainPrice2.amount = longValue2;
                    b98.s(context2, i2, tLMethod_payments_updateStarGiftOnchainPrice2, Boolean.TRUE, z6cVar2, bi7Var2, j3, new q88(tL_starGiftUnique2, longValue2, context2, i2, z6cVar2, b98.j(tL_starGiftUnique2), u9bVar2), null);
                    return;
                }
                return;
        }
    }
}
