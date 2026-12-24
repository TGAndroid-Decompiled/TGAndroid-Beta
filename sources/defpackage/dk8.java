package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class dk8 implements kyc {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public dk8(dl8 dl8Var, kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, bk8 bk8Var) {
        this.e = dl8Var;
        this.b = klVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = bk8Var;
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
                ((dl8) obj5).O0((kl) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (bk8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                yu9 yu9Var = (yu9) obj5;
                kl klVar = (kl) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((ef) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    pdb pdbVar = new pdb(klVar, tL_payments_paymentFormStarGift);
                    Context context = yu9Var.getContext();
                    h8c h8cVar = yu9Var.K0;
                    int i = yu9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String k = yz6.k(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new rdb(context, h8cVar, tL_starGiftUnique, pdbVar, i, j, k, true, new g55(yu9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((meb) obj5).i1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (l31) obj, (g85) obj2);
                return;
        }
    }

    public dk8(yu9 yu9Var, ef efVar, kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = yu9Var;
        this.f = efVar;
        this.b = klVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public dk8(meb mebVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, g85 g85Var) {
        this.e = mebVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = g85Var;
    }
}
