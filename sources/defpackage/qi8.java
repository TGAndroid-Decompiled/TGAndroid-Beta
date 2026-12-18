package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qi8 implements yvc {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public qi8(qj8 qj8Var, kk kkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, oi8 oi8Var) {
        this.e = qj8Var;
        this.b = kkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = oi8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((qj8) obj5).O0((kk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (oi8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                ht9 ht9Var = (ht9) obj5;
                kk kkVar = (kk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((ee) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    sbb sbbVar = new sbb(kkVar, tL_payments_paymentFormStarGift);
                    Context context = ht9Var.getContext();
                    f6c f6cVar = ht9Var.K0;
                    int i = ht9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String k = ny6.k(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new ubb(context, f6cVar, tL_starGiftUnique, sbbVar, i, j, k, true, new c45(ht9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((pcb) obj5).g1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (k21) obj, (y65) obj2);
                return;
        }
    }

    public qi8(ht9 ht9Var, ee eeVar, kk kkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = ht9Var;
        this.f = eeVar;
        this.b = kkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public qi8(pcb pcbVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, y65 y65Var) {
        this.e = pcbVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = y65Var;
    }
}
