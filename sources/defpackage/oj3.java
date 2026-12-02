package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class oj3 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final as7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public oj3(rl3 rl3Var, pd pdVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = rl3Var;
        this.d = pdVar;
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
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                ol.d3(new cj3((rl3) as7Var, (pd) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                zg7 zg7Var = (zg7) as7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                lg7 lg7Var = (lg7) obj;
                if (tL_error == null) {
                    ol.e3(new oe7(zg7Var, this.b, runnable, (byte) 1), 1000L);
                    return;
                }
                ol.d3(new rd7(zg7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (lg7Var != null) {
                    ol.d3(new re7(lg7Var, tL_error, (byte) 1));
                    return;
                }
                return;
            default:
                q0b q0bVar = (q0b) as7Var;
                q0bVar.getClass();
                ol.d3(new cj3(q0bVar, (j11) obj3, (pd) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public oj3(zg7 zg7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, lg7 lg7Var) {
        this.c = zg7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = lg7Var;
    }

    public oj3(q0b q0bVar, j11 j11Var, pd pdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = q0bVar;
        this.e = j11Var;
        this.d = pdVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
