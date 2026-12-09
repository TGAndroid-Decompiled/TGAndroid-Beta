package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ab8 implements glc {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public ab8(bc8 bc8Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ya8 ya8Var) {
        this.e = bc8Var;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = ya8Var;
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
                ((bc8) obj5).G0((jk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (ya8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                il9 il9Var = (il9) obj5;
                jk jkVar = (jk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((de) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    k2b k2bVar = new k2b(jkVar, tL_payments_paymentFormStarGift);
                    Context context = il9Var.getContext();
                    iwb iwbVar = il9Var.H0;
                    int i = il9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = j07.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new m2b(context, iwbVar, tL_starGiftUnique, k2bVar, i, j, m, true, new kz4(il9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((h3b) obj5).e1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (u11) obj, (d25) obj2);
                return;
        }
    }

    public ab8(il9 il9Var, de deVar, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = il9Var;
        this.f = deVar;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public ab8(h3b h3bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, d25 d25Var) {
        this.e = h3bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = d25Var;
    }
}
