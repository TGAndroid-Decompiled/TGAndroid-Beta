package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class bj8 implements cxc {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public bj8(ck8 ck8Var, kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, zi8 zi8Var) {
        this.e = ck8Var;
        this.b = klVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = zi8Var;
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
                ((ck8) obj5).O0((kl) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (zi8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                yt9 yt9Var = (yt9) obj5;
                kl klVar = (kl) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((ef) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    qcb qcbVar = new qcb(klVar, tL_payments_paymentFormStarGift);
                    Context context = yt9Var.getContext();
                    z6c z6cVar = yt9Var.K0;
                    int i = yt9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String l = jz6.l(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new scb(context, z6cVar, tL_starGiftUnique, qcbVar, i, j, l, true, new e55(yt9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((ndb) obj5).i1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (j31) obj, (e85) obj2);
                return;
        }
    }

    public bj8(yt9 yt9Var, ef efVar, kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = yt9Var;
        this.f = efVar;
        this.b = klVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public bj8(ndb ndbVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, e85 e85Var) {
        this.e = ndbVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = e85Var;
    }
}
