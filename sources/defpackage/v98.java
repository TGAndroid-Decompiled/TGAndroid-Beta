package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v98 implements mkc {
    public final byte a = 2;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public v98(wa8 wa8Var, dk dkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, t98 t98Var) {
        this.e = wa8Var;
        this.b = dkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = t98Var;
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
                ((wa8) obj5).G0((dk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (t98) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                ok9 ok9Var = (ok9) obj5;
                dk dkVar = (dk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((wd) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    p1b p1bVar = new p1b(dkVar, tL_payments_paymentFormStarGift);
                    Context context = ok9Var.getContext();
                    nvb nvbVar = ok9Var.H0;
                    int i = ok9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = ez6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new r1b(context, nvbVar, tL_starGiftUnique, p1bVar, i, j, m, true, new gz4(ok9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((m2b) obj5).e1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (p11) obj, (z05) obj2);
                return;
        }
    }

    public v98(ok9 ok9Var, wd wdVar, dk dkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = ok9Var;
        this.f = wdVar;
        this.b = dkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public v98(m2b m2bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, z05 z05Var) {
        this.e = m2bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = z05Var;
    }
}
