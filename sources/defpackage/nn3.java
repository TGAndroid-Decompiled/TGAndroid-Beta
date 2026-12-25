package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.ui.Wallet.WalletEngine2;
public final class nn3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public nn3(eq3 eq3Var, ef efVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = eq3Var;
        this.d = efVar;
        this.e = tLObject;
        this.f = user;
        this.h = chat;
        this.b = j;
        this.n = tL_error;
        this.r = tLMethod_messages_checkHistoryImportPeer;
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
                ((eq3) obj7).a4((ef) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLMethod_messages_checkHistoryImportPeer) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                z6c z6cVar = (z6c) obj5;
                gs9 gs9Var = new gs9(context, z6cVar, this.b, (byte[]) obj4);
                gs9Var.E0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                gs9Var.t1 = new as9((Runnable) obj3, (b61) obj2, context, z6cVar, (Runnable) obj);
                gs9Var.show();
                return;
            case 2:
                ndb ndbVar = (ndb) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                ndbVar.getClass();
                boolean z = false;
                ((j31) obj4).c(false);
                ((ef) obj6).dismiss();
                if (((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = ndbVar.C2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    ndbVar.o2(tL_starGiftUnique, z, null, null);
                    cn.g3(new xab(ndbVar, tL_starGiftUnique, (byte) 7));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new thb(ndbVar.getContext(), ndbVar.K0, this.b, 16, null, new xab(ndbVar, charSequence, (byte) 8), 0L).show();
                        return;
                    }
                    ndbVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                yoc yocVar = (yoc) obj7;
                qh7 qh7Var = (qh7) obj6;
                u41 u41Var = (u41) obj2;
                yocVar.getClass();
                TLRPC.Message message = qh7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = onc.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                yocVar.getMessagesStorage().c2(u41Var.a, qh7Var.k);
                yocVar.Q.remove(u41Var);
                cn.h3((lq8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (xwc) obj);
                return;
        }
    }

    public nn3(ndb ndbVar, j31 j31Var, ef efVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = ndbVar;
        this.f = j31Var;
        this.d = efVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public nn3(yoc yocVar, qh7 qh7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, u41 u41Var, lq8 lq8Var, long j) {
        this.a = (byte) 3;
        this.c = yocVar;
        this.d = qh7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = u41Var;
        this.r = lq8Var;
        this.b = j;
    }

    public nn3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
