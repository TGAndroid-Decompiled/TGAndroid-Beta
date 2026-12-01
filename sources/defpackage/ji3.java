package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class ji3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ji3(yk3 yk3Var, hd hdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = yk3Var;
        this.d = hdVar;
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
                ((yk3) obj7).R3((hd) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                ysb ysbVar = (ysb) obj5;
                ig9 ig9Var = new ig9(context, ysbVar, this.b, (byte[]) obj4);
                ig9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                ig9Var.q1 = new bg9((Runnable) obj3, (p31) obj2, context, ysbVar, (Runnable) obj);
                ig9Var.show();
                return;
            case 2:
                wza wzaVar = (wza) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                wzaVar.getClass();
                boolean z = false;
                ((x01) obj4).c(false);
                ((hd) obj6).dismiss();
                if (((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = wzaVar.w2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    wzaVar.j2(tL_starGiftUnique, z, null, null);
                    gl.d3(new bca(wzaVar, tL_starGiftUnique, (byte) 23));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new b4b(wzaVar.getContext(), wzaVar.H0, this.b, 16, null, new bca(wzaVar, charSequence, (byte) 24), 0L).show();
                        return;
                    }
                    wzaVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                dac dacVar = (dac) obj7;
                a87 a87Var = (a87) obj6;
                h21 h21Var = (h21) obj2;
                dacVar.getClass();
                TLRPC.Message message = a87Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = u8c.G0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                dacVar.getMessagesStorage().Z1(h21Var.a, a87Var.k);
                dacVar.M.remove(h21Var);
                gl.e3((ye8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (nhc) obj);
                return;
        }
    }

    public ji3(wza wzaVar, x01 x01Var, hd hdVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = wzaVar;
        this.f = x01Var;
        this.d = hdVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public ji3(dac dacVar, a87 a87Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, h21 h21Var, ye8 ye8Var, long j) {
        this.a = (byte) 3;
        this.c = dacVar;
        this.d = a87Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = h21Var;
        this.r = ye8Var;
        this.b = j;
    }

    public ji3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
