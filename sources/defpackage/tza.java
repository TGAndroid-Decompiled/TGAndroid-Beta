package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tza {
    public final xj a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final wj c;

    public tza(xj xjVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = xjVar;
        this.b = tL_payments_paymentFormStarGift;
        c3b[][] c3bVarArr = c3b.S;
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
        xj xjVar2 = xj.a;
        if (xjVar == xjVar2) {
            this.c = wj.h(j, xjVar2);
            return;
        }
        xj xjVar3 = xj.b;
        if (xjVar == xjVar3) {
            this.c = wj.j(j, xjVar3);
        } else {
            this.c = wj.j(0L, xjVar2);
        }
    }
}
