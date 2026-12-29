package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class nk3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public nk3(an3 an3Var, ze zeVar, TLObject tLObject, k2d k2dVar, bxb bxbVar, long j, TLRPC.TL_error tL_error, nyd nydVar) {
        this.a = (byte) 0;
        this.c = an3Var;
        this.d = zeVar;
        this.e = tLObject;
        this.f = k2dVar;
        this.h = bxbVar;
        this.b = j;
        this.n = tL_error;
        this.r = nydVar;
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
                ((an3) obj7).a4((ze) obj6, (TLObject) obj5, (k2d) obj4, (bxb) obj3, this.b, (TLRPC.TL_error) obj2, (nyd) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                ule uleVar = (ule) obj5;
                ml9 ml9Var = new ml9(context, uleVar, this.b, (byte[]) obj4);
                ml9Var.F0((l9d) obj7);
                ml9Var.t1 = new vn2((Runnable) obj3, (v41) obj2, context, uleVar, (Runnable) obj, (byte) 13);
                ml9Var.show();
                return;
            case 2:
                v4b v4bVar = (v4b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                v4bVar.getClass();
                boolean z = false;
                ((e21) obj4).c(false);
                ((ze) obj6).dismiss();
                if (((TLObject) obj5) instanceof aid) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof nsc) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    voc vocVar = v4bVar.C2;
                    if (vocVar != null) {
                        z = vocVar.refunded;
                    }
                    v4bVar.o2(tL_starGiftUnique, z, null, null);
                    nm.h3(new o1b(v4bVar, tL_starGiftUnique, (byte) 10));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new a9b(v4bVar.getContext(), v4bVar.K0, this.b, 16, null, new o1b(v4bVar, charSequence, (byte) 11), 0L).show();
                        return;
                    }
                    v4bVar.i().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                x3f x3fVar = (x3f) obj7;
                dc7 dc7Var = (dc7) obj6;
                p31 p31Var = (p31) obj2;
                x3fVar.getClass();
                TLRPC.Message message = dc7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = h2f.L0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                x3fVar.getMessagesStorage().e2(p31Var.a, dc7Var.k);
                x3fVar.V.remove(p31Var);
                nm.i3((pk8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (pbf) obj);
                return;
        }
    }

    public nk3(v4b v4bVar, e21 e21Var, ze zeVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = v4bVar;
        this.f = e21Var;
        this.d = zeVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public nk3(x3f x3fVar, dc7 dc7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, p31 p31Var, pk8 pk8Var, long j) {
        this.a = (byte) 3;
        this.c = x3fVar;
        this.d = dc7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = p31Var;
        this.r = pk8Var;
        this.b = j;
    }

    public nk3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
