package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class m68 implements ngc {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public m68(n78 n78Var, pj pjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, k68 k68Var) {
        this.e = n78Var;
        this.b = pjVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = k68Var;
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
                ((n78) obj5).F0((pj) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (k68) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                dh9 dh9Var = (dh9) obj5;
                pj pjVar = (pj) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((id) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    vxa vxaVar = new vxa(pjVar, tL_payments_paymentFormStarGift);
                    Context context = dh9Var.getContext();
                    trb trbVar = dh9Var.J0;
                    int i = dh9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = uv6.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new xxa(context, trbVar, tL_starGiftUnique, vxaVar, i, j, m, true, new ax4(dh9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((sya) obj5).k1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (m01) obj, (ty4) obj2);
                return;
        }
    }

    public m68(dh9 dh9Var, id idVar, pj pjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = dh9Var;
        this.f = idVar;
        this.b = pjVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public m68(sya syaVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, ty4 ty4Var) {
        this.e = syaVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = ty4Var;
    }
}
