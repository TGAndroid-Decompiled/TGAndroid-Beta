package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jdb {
    public final il a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final hl c;

    public jdb(il ilVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = ilVar;
        this.b = tL_payments_paymentFormStarGift;
        sgb[][] sgbVarArr = sgb.S;
        if (tL_payments_paymentFormStarGift != null) {
            ArrayList<u5c> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                u5c u5cVar = arrayList.get(i);
                i++;
                j += u5cVar.amount;
            }
        } else {
            j = 0;
        }
        il ilVar2 = il.a;
        if (ilVar == ilVar2) {
            this.c = hl.h(j, ilVar2);
            return;
        }
        il ilVar3 = il.b;
        if (ilVar == ilVar3) {
            this.c = hl.j(j, ilVar3);
        } else {
            this.c = hl.j(0L, ilVar2);
        }
    }
}
