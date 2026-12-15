package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class lk3 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final nv7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public lk3(om3 om3Var, de deVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = om3Var;
        this.d = deVar;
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
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new ak3((om3) nv7Var, (de) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                lj7 lj7Var = (lj7) nv7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                wi7 wi7Var = (wi7) obj;
                if (tL_error == null) {
                    bm.g3(new ch7(lj7Var, this.b, runnable, (byte) 0), 1000L);
                    return;
                }
                bm.f3(new bg7(lj7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (wi7Var != null) {
                    bm.f3(new dh7(wi7Var, tL_error, (byte) 0));
                    return;
                }
                return;
            default:
                s4b s4bVar = (s4b) nv7Var;
                s4bVar.getClass();
                bm.f3(new ak3(s4bVar, (u11) obj3, (de) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public lk3(lj7 lj7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, wi7 wi7Var) {
        this.c = lj7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = wi7Var;
    }

    public lk3(s4b s4bVar, u11 u11Var, de deVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = s4bVar;
        this.e = u11Var;
        this.d = deVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
