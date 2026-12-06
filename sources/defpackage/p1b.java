package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p1b {
    public final dk a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final ck c;

    public p1b(dk dkVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = dkVar;
        this.b = tL_payments_paymentFormStarGift;
        x4b[][] x4bVarArr = x4b.S;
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
        dk dkVar2 = dk.a;
        if (dkVar == dkVar2) {
            this.c = ck.h(j, dkVar2);
            return;
        }
        dk dkVar3 = dk.b;
        if (dkVar == dkVar3) {
            this.c = ck.j(j, dkVar3);
        } else {
            this.c = ck.j(0L, dkVar2);
        }
    }
}
