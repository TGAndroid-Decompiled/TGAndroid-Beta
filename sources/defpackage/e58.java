package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class e58 implements gfc {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public e58(g68 g68Var, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, c58 c58Var) {
        this.e = g68Var;
        this.b = ojVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = c58Var;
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
                ((g68) obj5).F0((oj) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (c58) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                wf9 wf9Var = (wf9) obj5;
                oj ojVar = (oj) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((hd) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    nwa nwaVar = new nwa(ojVar, tL_payments_paymentFormStarGift);
                    Context context = wf9Var.getContext();
                    kqb kqbVar = wf9Var.J0;
                    int i = wf9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = uv6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new pwa(context, kqbVar, tL_starGiftUnique, nwaVar, i, j, m, true, new fw4(wf9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((kxa) obj5).k1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (m01) obj, (yx4) obj2);
                return;
        }
    }

    public e58(wf9 wf9Var, hd hdVar, oj ojVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = wf9Var;
        this.f = hdVar;
        this.b = ojVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public e58(kxa kxaVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, yx4 yx4Var) {
        this.e = kxaVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = yx4Var;
    }
}
