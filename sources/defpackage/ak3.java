package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class ak3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ak3(om3 om3Var, de deVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = om3Var;
        this.d = deVar;
        this.e = tLObject;
        this.f = user;
        this.h = chat;
        this.b = j;
        this.n = tL_error;
        this.r = tL_messages_checkHistoryImportPeer;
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
                ((om3) obj7).T3((de) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                cyb cybVar = (cyb) obj5;
                rk9 rk9Var = new rk9(context, cybVar, this.b, (byte[]) obj4);
                rk9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                rk9Var.q1 = new lk9((Runnable) obj3, (m41) obj2, context, cybVar, (Runnable) obj);
                rk9Var.show();
                return;
            case 2:
                v4b v4bVar = (v4b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                v4bVar.getClass();
                boolean z = false;
                ((u11) obj4).c(false);
                ((de) obj6).dismiss();
                if (((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = v4bVar.z2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    v4bVar.k2(tL_starGiftUnique, z, null, null);
                    bm.f3(new dra(v4bVar, tL_starGiftUnique, (byte) 7));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new b9b(v4bVar.getContext(), v4bVar.H0, this.b, 16, null, new dra(v4bVar, charSequence, (byte) 11), 0L).show();
                        return;
                    }
                    v4bVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                lfc lfcVar = (lfc) obj7;
                db7 db7Var = (db7) obj6;
                e31 e31Var = (e31) obj2;
                lfcVar.getClass();
                TLRPC.Message message = db7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = bec.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                lfcVar.getMessagesStorage().c2(e31Var.a, db7Var.k);
                lfcVar.N.remove(e31Var);
                bm.g3((hj8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (xmc) obj);
                return;
        }
    }

    public ak3(v4b v4bVar, u11 u11Var, de deVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = v4bVar;
        this.f = u11Var;
        this.d = deVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public ak3(lfc lfcVar, db7 db7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, e31 e31Var, hj8 hj8Var, long j) {
        this.a = (byte) 3;
        this.c = lfcVar;
        this.d = db7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = e31Var;
        this.r = hj8Var;
        this.b = j;
    }

    public ak3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
