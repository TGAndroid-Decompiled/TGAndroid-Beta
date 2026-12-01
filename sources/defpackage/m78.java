package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class m78 implements phc {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public m78(n88 n88Var, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, k78 k78Var) {
        this.e = n88Var;
        this.b = ojVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = k78Var;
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
                ((n88) obj5).F0((oj) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (k78) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                ei9 ei9Var = (ei9) obj5;
                oj ojVar = (oj) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((hd) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    wya wyaVar = new wya(ojVar, tL_payments_paymentFormStarGift);
                    Context context = ei9Var.getContext();
                    vsb vsbVar = ei9Var.H0;
                    int i = ei9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = rw6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new yya(context, vsbVar, tL_starGiftUnique, wyaVar, i, j, m, true, new wx4(ei9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((tza) obj5).e1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (x01) obj, (pz4) obj2);
                return;
        }
    }

    public m78(ei9 ei9Var, hd hdVar, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = ei9Var;
        this.f = hdVar;
        this.b = ojVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public m78(tza tzaVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, pz4 pz4Var) {
        this.e = tzaVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = pz4Var;
    }
}
