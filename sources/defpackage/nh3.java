package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class nh3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public nh3(dk3 dk3Var, hd hdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = dk3Var;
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
                ((dk3) obj7).R3((hd) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                f63 f63Var = (f63) obj5;
                xd9 xd9Var = new xd9(context, f63Var, this.b, (byte[]) obj4);
                xd9Var.J0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                xd9Var.u1 = new qd9((xn1) obj3, (e31) obj2, context, f63Var, (ugc) obj);
                xd9Var.show();
                return;
            case 2:
                kxa kxaVar = (kxa) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                kxaVar.getClass();
                boolean z = false;
                ((m01) obj4).c(false);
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
                    TL_stars.SavedStarGift savedStarGift = kxaVar.A2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    kxaVar.p2(tL_starGiftUnique, z, null, null);
                    gl.d3(new x9a(kxaVar, tL_starGiftUnique, (byte) 22));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new r1b(kxaVar.getContext(), kxaVar.J0, this.b, 16, null, new x9a(kxaVar, charSequence, (byte) 23), 0L).show();
                        return;
                    }
                    kxaVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                r7c r7cVar = (r7c) obj7;
                y57 y57Var = (y57) obj6;
                w11 w11Var = (w11) obj2;
                r7cVar.getClass();
                TLRPC.Message message = y57Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = i6c.M0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                r7cVar.getMessagesStorage().Z1(w11Var.a, y57Var.k);
                r7cVar.M.remove(w11Var);
                gl.e3((nc8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (bfc) obj);
                return;
        }
    }

    public nh3(kxa kxaVar, m01 m01Var, hd hdVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = kxaVar;
        this.f = m01Var;
        this.d = hdVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public nh3(r7c r7cVar, y57 y57Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, w11 w11Var, nc8 nc8Var, long j) {
        this.a = (byte) 3;
        this.c = r7cVar;
        this.d = y57Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = w11Var;
        this.r = nc8Var;
        this.b = j;
    }

    public nh3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
