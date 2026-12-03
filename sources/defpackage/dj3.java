package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class dj3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public dj3(sl3 sl3Var, qd qdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = sl3Var;
        this.d = qdVar;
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
                ((sl3) obj7).S3((qd) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                stb stbVar = (stb) obj5;
                yg9 yg9Var = new yg9(context, stbVar, this.b, (byte[]) obj4);
                yg9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                yg9Var.q1 = new sg9((Runnable) obj3, (c41) obj2, context, stbVar, (Runnable) obj);
                yg9Var.show();
                return;
            case 2:
                q0b q0bVar = (q0b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                q0bVar.getClass();
                boolean z = false;
                ((k11) obj4).c(false);
                ((qd) obj6).dismiss();
                if (((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = q0bVar.w2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    q0bVar.j2(tL_starGiftUnique, z, null, null);
                    pl.e3(new kca(q0bVar, tL_starGiftUnique, (byte) 24));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new v4b(q0bVar.getContext(), q0bVar.H0, this.b, 16, null, new kca(q0bVar, charSequence, (byte) 25), 0L).show();
                        return;
                    }
                    q0bVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                zac zacVar = (zac) obj7;
                u87 u87Var = (u87) obj6;
                u21 u21Var = (u21) obj2;
                zacVar.getClass();
                TLRPC.Message message = u87Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = p9c.G0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                zacVar.getMessagesStorage().a2(u21Var.a, u87Var.k);
                zacVar.M.remove(u21Var);
                pl.f3((pf8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (lic) obj);
                return;
        }
    }

    public dj3(q0b q0bVar, k11 k11Var, qd qdVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = q0bVar;
        this.f = k11Var;
        this.d = qdVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public dj3(zac zacVar, u87 u87Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, u21 u21Var, pf8 pf8Var, long j) {
        this.a = (byte) 3;
        this.c = zacVar;
        this.d = u87Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = u21Var;
        this.r = pf8Var;
        this.b = j;
    }

    public dj3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
