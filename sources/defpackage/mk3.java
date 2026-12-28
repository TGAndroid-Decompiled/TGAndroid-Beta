package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class mk3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public mk3(zm3 zm3Var, ze zeVar, TLObject tLObject, qzc qzcVar, tub tubVar, long j, TLRPC.TL_error tL_error, svd svdVar) {
        this.a = (byte) 0;
        this.c = zm3Var;
        this.d = zeVar;
        this.e = tLObject;
        this.f = qzcVar;
        this.h = tubVar;
        this.b = j;
        this.n = tL_error;
        this.r = svdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((zm3) obj7).a4((ze) obj6, (TLObject) obj5, (qzc) obj4, (tub) obj3, this.b, (TLRPC.TL_error) obj2, (svd) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                wie wieVar = (wie) obj5;
                uj9 uj9Var = new uj9(context, wieVar, this.b, (byte[]) obj4);
                uj9Var.F0((r6d) obj7);
                uj9Var.t1 = new un2((Runnable) obj3, (u41) obj2, context, wieVar, (Runnable) obj, (byte) 13);
                uj9Var.show();
                return;
            case 2:
                c3b c3bVar = (c3b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                c3bVar.getClass();
                boolean z = false;
                ((d21) obj4).c(false);
                ((ze) obj6).dismiss();
                if (((TLObject) obj5) instanceof gfd) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof vpc) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    dmc dmcVar = c3bVar.C2;
                    if (dmcVar != null) {
                        z = dmcVar.refunded;
                    }
                    c3bVar.o2(tL_starGiftUnique, z, null, null);
                    nm.h3(new r0b(c3bVar, tL_starGiftUnique, (byte) 5));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new h7b(c3bVar.getContext(), c3bVar.K0, this.b, 16, null, new r0b(c3bVar, charSequence, (byte) 6), 0L).show();
                        return;
                    }
                    c3bVar.i().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                i0f i0fVar = (i0f) obj7;
                xa7 xa7Var = (xa7) obj6;
                o31 o31Var = (o31) obj2;
                i0fVar.getClass();
                TLRPC.Message message = xa7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = yye.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                i0fVar.getMessagesStorage().d2(o31Var.a, xa7Var.k);
                i0fVar.R.remove(o31Var);
                nm.i3((xi8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (y7f) obj);
                return;
        }
    }

    public mk3(c3b c3bVar, d21 d21Var, ze zeVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = c3bVar;
        this.f = d21Var;
        this.d = zeVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public mk3(i0f i0fVar, xa7 xa7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, o31 o31Var, xi8 xi8Var, long j) {
        this.a = (byte) 3;
        this.c = i0fVar;
        this.d = xa7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = o31Var;
        this.r = xi8Var;
        this.b = j;
    }

    public mk3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = bArr;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }
}
