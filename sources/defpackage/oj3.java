package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class oj3 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final nt7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public oj3(rl3 rl3Var, qd qdVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = rl3Var;
        this.d = qdVar;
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
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                pl.e3(new cj3((rl3) nt7Var, (qd) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                kh7 kh7Var = (kh7) nt7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                wg7 wg7Var = (wg7) obj;
                if (tL_error == null) {
                    pl.f3(new bf7(kh7Var, this.b, runnable, (byte) 1), 1000L);
                    return;
                }
                pl.e3(new ed7(kh7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (wg7Var != null) {
                    pl.e3(new df7(wg7Var, tL_error, (byte) 1));
                    return;
                }
                return;
            default:
                d2b d2bVar = (d2b) nt7Var;
                d2bVar.getClass();
                pl.e3(new cj3(d2bVar, (k11) obj3, (qd) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public oj3(kh7 kh7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, wg7 wg7Var) {
        this.c = kh7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = wg7Var;
    }

    public oj3(d2b d2bVar, k11 k11Var, qd qdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = d2bVar;
        this.e = k11Var;
        this.d = qdVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
