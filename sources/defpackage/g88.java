package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class g88 implements qic {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public g88(h98 h98Var, xj xjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, e88 e88Var) {
        this.e = h98Var;
        this.b = xjVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = e88Var;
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
                ((h98) obj5).G0((xj) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (e88) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                xi9 xi9Var = (xi9) obj5;
                xj xjVar = (xj) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((qd) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    tza tzaVar = new tza(xjVar, tL_payments_paymentFormStarGift);
                    Context context = xi9Var.getContext();
                    stb stbVar = xi9Var.H0;
                    int i = xi9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = x07.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new vza(context, stbVar, tL_starGiftUnique, tzaVar, i, j, m, true, new sy4(xi9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((q0b) obj5).e1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (k11) obj, (l05) obj2);
                return;
        }
    }

    public g88(xi9 xi9Var, qd qdVar, xj xjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = xi9Var;
        this.f = qdVar;
        this.b = xjVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public g88(q0b q0bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, l05 l05Var) {
        this.e = q0bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = l05Var;
    }
}
