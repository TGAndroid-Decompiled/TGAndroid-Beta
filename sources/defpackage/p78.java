package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p78 implements shc {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public p78(q88 q88Var, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, n78 n78Var) {
        this.e = q88Var;
        this.b = ojVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = n78Var;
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
                ((q88) obj5).F0((oj) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (n78) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                hi9 hi9Var = (hi9) obj5;
                oj ojVar = (oj) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((hd) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    zya zyaVar = new zya(ojVar, tL_payments_paymentFormStarGift);
                    Context context = hi9Var.getContext();
                    ysb ysbVar = hi9Var.H0;
                    int i = hi9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = sw6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new bza(context, ysbVar, tL_starGiftUnique, zyaVar, i, j, m, true, new xx4(hi9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((wza) obj5).e1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (x01) obj, (qz4) obj2);
                return;
        }
    }

    public p78(hi9 hi9Var, hd hdVar, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = hi9Var;
        this.f = hdVar;
        this.b = ojVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public p78(wza wzaVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, qz4 qz4Var) {
        this.e = wzaVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = qz4Var;
    }
}
