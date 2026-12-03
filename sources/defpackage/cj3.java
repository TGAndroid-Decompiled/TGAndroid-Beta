package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class cj3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public cj3(rl3 rl3Var, pd pdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = rl3Var;
        this.d = pdVar;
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
                ((rl3) obj7).S3((pd) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                rtb rtbVar = (rtb) obj5;
                xg9 xg9Var = new xg9(context, rtbVar, this.b, (byte[]) obj4);
                xg9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                xg9Var.q1 = new rg9((Runnable) obj3, (b41) obj2, context, rtbVar, (Runnable) obj);
                xg9Var.show();
                return;
            case 2:
                p0b p0bVar = (p0b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                p0bVar.getClass();
                boolean z = false;
                ((j11) obj4).c(false);
                ((pd) obj6).dismiss();
                if (((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = p0bVar.w2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    p0bVar.j2(tL_starGiftUnique, z, null, null);
                    ol.d3(new jca(p0bVar, tL_starGiftUnique, (byte) 24));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new u4b(p0bVar.getContext(), p0bVar.H0, this.b, 16, null, new jca(p0bVar, charSequence, (byte) 25), 0L).show();
                        return;
                    }
                    p0bVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                yac yacVar = (yac) obj7;
                s87 s87Var = (s87) obj6;
                t21 t21Var = (t21) obj2;
                yacVar.getClass();
                TLRPC.Message message = s87Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = o9c.G0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                yacVar.getMessagesStorage().Z1(t21Var.a, s87Var.k);
                yacVar.M.remove(t21Var);
                ol.e3((of8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (kic) obj);
                return;
        }
    }

    public cj3(p0b p0bVar, j11 j11Var, pd pdVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = p0bVar;
        this.f = j11Var;
        this.d = pdVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public cj3(yac yacVar, s87 s87Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, t21 t21Var, of8 of8Var, long j) {
        this.a = (byte) 3;
        this.c = yacVar;
        this.d = s87Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = t21Var;
        this.r = of8Var;
        this.b = j;
    }

    public cj3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
