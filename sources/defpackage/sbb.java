package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sbb {
    public final kk a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final jk c;

    public sbb(kk kkVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = kkVar;
        this.b = tL_payments_paymentFormStarGift;
        afb[][] afbVarArr = afb.S;
        if (tL_payments_paymentFormStarGift != null) {
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j += tL_labeledPrice.amount;
            }
        } else {
            j = 0;
        }
        kk kkVar2 = kk.a;
        if (kkVar == kkVar2) {
            this.c = jk.h(j, kkVar2);
            return;
        }
        kk kkVar3 = kk.b;
        if (kkVar == kkVar3) {
            this.c = jk.j(j, kkVar3);
        } else {
            this.c = jk.j(0L, kkVar2);
        }
    }
}
