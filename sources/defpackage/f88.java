package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class f88 implements pic {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public f88(g98 g98Var, wj wjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, d88 d88Var) {
        this.e = g98Var;
        this.b = wjVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = d88Var;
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
                ((g98) obj5).G0((wj) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (d88) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                wi9 wi9Var = (wi9) obj5;
                wj wjVar = (wj) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((pd) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    sza szaVar = new sza(wjVar, tL_payments_paymentFormStarGift);
                    Context context = wi9Var.getContext();
                    rtb rtbVar = wi9Var.H0;
                    int i = wi9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = my6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new uza(context, rtbVar, tL_starGiftUnique, szaVar, i, j, m, true, new qy4(wi9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((p0b) obj5).e1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (j11) obj, (j05) obj2);
                return;
        }
    }

    public f88(wi9 wi9Var, pd pdVar, wj wjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = wi9Var;
        this.f = pdVar;
        this.b = wjVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public f88(p0b p0bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, j05 j05Var) {
        this.e = p0bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = j05Var;
    }
}
