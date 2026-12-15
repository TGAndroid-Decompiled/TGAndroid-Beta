package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class kk3 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final kv7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public kk3(nm3 nm3Var, de deVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = nm3Var;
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
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new zj3((nm3) kv7Var, (de) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                ij7 ij7Var = (ij7) kv7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                ti7 ti7Var = (ti7) obj;
                if (tL_error == null) {
                    bm.g3(new zg7(ij7Var, this.b, runnable, (byte) 0), 1000L);
                    return;
                }
                bm.f3(new yf7(ij7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (ti7Var != null) {
                    bm.f3(new ah7(ti7Var, tL_error, (byte) 0));
                    return;
                }
                return;
            default:
                p4b p4bVar = (p4b) kv7Var;
                p4bVar.getClass();
                bm.f3(new zj3(p4bVar, (u11) obj3, (de) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public kk3(ij7 ij7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, ti7 ti7Var) {
        this.c = ij7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = ti7Var;
    }

    public kk3(p4b p4bVar, u11 u11Var, de deVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = p4bVar;
        this.e = u11Var;
        this.d = deVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
