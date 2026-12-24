package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.ui.Wallet.WalletEngine2;
public final class pn3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public pn3(gq3 gq3Var, ef efVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = gq3Var;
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
                ((gq3) obj7).a4((ef) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLMethod_messages_checkHistoryImportPeer) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                h8c h8cVar = (h8c) obj5;
                gt9 gt9Var = new gt9(context, h8cVar, this.b, (byte[]) obj4);
                gt9Var.E0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                gt9Var.t1 = new at9((Runnable) obj3, (d61) obj2, context, h8cVar, (Runnable) obj);
                gt9Var.show();
                return;
            case 2:
                meb mebVar = (meb) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                mebVar.getClass();
                boolean z = false;
                ((l31) obj4).c(false);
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
                    TL_stars.SavedStarGift savedStarGift = mebVar.C2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    mebVar.o2(tL_starGiftUnique, z, null, null);
                    cn.g3(new abb(mebVar, tL_starGiftUnique, (byte) 10));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new sib(mebVar.getContext(), mebVar.K0, this.b, 16, null, new abb(mebVar, charSequence, (byte) 11), 0L).show();
                        return;
                    }
                    mebVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                hqc hqcVar = (hqc) obj7;
                fi7 fi7Var = (fi7) obj6;
                w41 w41Var = (w41) obj2;
                hqcVar.getClass();
                TLRPC.Message message = fi7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = voc.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                hqcVar.getMessagesStorage().c2(w41Var.a, fi7Var.k);
                hqcVar.Q.remove(w41Var);
                cn.h3((lr8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (fyc) obj);
                return;
        }
    }

    public pn3(meb mebVar, l31 l31Var, ef efVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = mebVar;
        this.f = l31Var;
        this.d = efVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public pn3(hqc hqcVar, fi7 fi7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, w41 w41Var, lr8 lr8Var, long j) {
        this.a = (byte) 3;
        this.c = hqcVar;
        this.d = fi7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = w41Var;
        this.r = lr8Var;
        this.b = j;
    }

    public pn3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
