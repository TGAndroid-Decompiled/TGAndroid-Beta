package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class mi3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public mi3(bl3 bl3Var, ie ieVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = bl3Var;
        this.d = ieVar;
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
                ((bl3) obj7).S3((ie) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                e73 e73Var = (e73) obj5;
                he9 he9Var = new he9(context, e73Var, this.b, (byte[]) obj4);
                he9Var.J0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                he9Var.u1 = new be9((vo1) obj3, (d41) obj2, context, e73Var, (fhc) obj);
                he9Var.show();
                return;
            case 2:
                sxa sxaVar = (sxa) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                sxaVar.getClass();
                boolean z = false;
                ((l11) obj4).c(false);
                ((ie) obj6).dismiss();
                if (((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = sxaVar.A2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    sxaVar.p2(tL_starGiftUnique, z, null, null);
                    hm.c3(new naa(sxaVar, tL_starGiftUnique, (byte) 20));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new x1b(sxaVar.getContext(), sxaVar.J0, this.b, 16, null, new naa(sxaVar, charSequence, (byte) 21), 0L).show();
                        return;
                    }
                    sxaVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                b8c b8cVar = (b8c) obj7;
                s67 s67Var = (s67) obj6;
                v21 v21Var = (v21) obj2;
                b8cVar.getClass();
                TLRPC.Message message = s67Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = s6c.M0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                b8cVar.getMessagesStorage().Z1(v21Var.a, s67Var.k);
                b8cVar.M.remove(v21Var);
                hm.d3((wc8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (mfc) obj);
                return;
        }
    }

    public mi3(sxa sxaVar, l11 l11Var, ie ieVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = sxaVar;
        this.f = l11Var;
        this.d = ieVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public mi3(b8c b8cVar, s67 s67Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, v21 v21Var, wc8 wc8Var, long j) {
        this.a = (byte) 3;
        this.c = b8cVar;
        this.d = s67Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = v21Var;
        this.r = wc8Var;
        this.b = j;
    }

    public mi3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
