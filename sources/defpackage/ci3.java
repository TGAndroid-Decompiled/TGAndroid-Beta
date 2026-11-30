package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ci3 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final hq7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public ci3(gk3 gk3Var, id idVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = gk3Var;
        this.d = idVar;
        this.e = user;
        this.f = chat;
        this.b = j;
        this.g = tL_messages_checkHistoryImportPeer;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                hl.d3(new qh3((gk3) hq7Var, (id) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                ef7 ef7Var = (ef7) hq7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                qe7 qe7Var = (qe7) obj;
                if (tL_error == null) {
                    hl.e3(new uc7(ef7Var, this.b, runnable, (byte) 1), 1000L);
                    return;
                }
                hl.d3(new xb7(ef7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (qe7Var != null) {
                    hl.d3(new xc7(qe7Var, tL_error, (byte) 1));
                    return;
                }
                return;
            default:
                sya syaVar = (sya) hq7Var;
                syaVar.getClass();
                hl.d3(new qh3(syaVar, (m01) obj3, (id) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public ci3(ef7 ef7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, qe7 qe7Var) {
        this.c = ef7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = qe7Var;
    }

    public ci3(sya syaVar, m01 m01Var, id idVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = syaVar;
        this.e = m01Var;
        this.d = idVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
