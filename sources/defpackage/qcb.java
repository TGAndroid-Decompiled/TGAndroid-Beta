package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qcb {
    public final kl a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final jl c;

    public qcb(kl klVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = klVar;
        this.b = tL_payments_paymentFormStarGift;
        zfb[][] zfbVarArr = zfb.S;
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
        kl klVar2 = kl.a;
        if (klVar == klVar2) {
            this.c = jl.h(j, klVar2);
            return;
        }
        kl klVar3 = kl.b;
        if (klVar == klVar3) {
            this.c = jl.j(j, klVar3);
        } else {
            this.c = jl.j(0L, klVar2);
        }
    }
}
