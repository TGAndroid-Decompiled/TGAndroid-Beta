package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class oj3 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final zr7 c;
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
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                ol.d3(new cj3((rl3) zr7Var, (pd) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                yg7 yg7Var = (yg7) zr7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                kg7 kg7Var = (kg7) obj;
                if (tL_error == null) {
                    ol.e3(new ne7(yg7Var, this.b, runnable, (byte) 1), 1000L);
                    return;
                }
                ol.d3(new qd7(yg7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (kg7Var != null) {
                    ol.d3(new qe7(kg7Var, tL_error, (byte) 1));
                    return;
                }
                return;
            default:
                p0b p0bVar = (p0b) zr7Var;
                p0bVar.getClass();
                ol.d3(new cj3(p0bVar, (j11) obj3, (pd) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public oj3(yg7 yg7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, kg7 kg7Var) {
        this.c = yg7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = kg7Var;
    }

    public oj3(p0b p0bVar, j11 j11Var, pd pdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = p0bVar;
        this.e = j11Var;
        this.d = pdVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
