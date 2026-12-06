package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class uj3 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final ut7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public uj3(xl3 xl3Var, wd wdVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = xl3Var;
        this.d = wdVar;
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
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                ul.e3(new ij3((xl3) ut7Var, (wd) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                qh7 qh7Var = (qh7) ut7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                ch7 ch7Var = (ch7) obj;
                if (tL_error == null) {
                    ul.f3(new jf7(qh7Var, this.b, runnable, (byte) 0), 1000L);
                    return;
                }
                ul.e3(new ie7(qh7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (ch7Var != null) {
                    ul.e3(new kf7(ch7Var, tL_error, (byte) 0));
                    return;
                }
                return;
            default:
                m2b m2bVar = (m2b) ut7Var;
                m2bVar.getClass();
                ul.e3(new ij3(m2bVar, (p11) obj3, (wd) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public uj3(qh7 qh7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, ch7 ch7Var) {
        this.c = qh7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = ch7Var;
    }

    public uj3(m2b m2bVar, p11 p11Var, wd wdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = m2bVar;
        this.e = p11Var;
        this.d = wdVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
