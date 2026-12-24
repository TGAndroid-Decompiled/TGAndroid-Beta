package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.tlgen.TLMethod_messages_editChatAdmin;
import org.telegram.ui.ActionBar.e;
public final class kk3 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final tw7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public kk3(om3 om3Var, de deVar, TLRPC.User user, TLRPC.Chat chat, long j, TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer) {
        this.c = om3Var;
        this.d = deVar;
        this.e = user;
        this.f = chat;
        this.b = j;
        this.g = tLMethod_messages_checkHistoryImportPeer;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                bm.g3(new wj3((om3) tw7Var, (de) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLMethod_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                pk7 pk7Var = (pk7) tw7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLMethod_messages_editChatAdmin tLMethod_messages_editChatAdmin = (TLMethod_messages_editChatAdmin) tLObject2;
                bk7 bk7Var = (bk7) obj;
                if (tL_error == null) {
                    bm.h3(new bi7(pk7Var, this.b, runnable, (byte) 0), 1000L);
                    return;
                }
                bm.g3(new og7(pk7Var, tL_error, eVar, tLMethod_messages_editChatAdmin, (byte) 3));
                if (bk7Var != null) {
                    bm.g3(new ci7(bk7Var, tL_error, (byte) 0));
                    return;
                }
                return;
            default:
                o6b o6bVar = (o6b) tw7Var;
                o6bVar.getClass();
                bm.g3(new wj3(o6bVar, (r11) obj3, (de) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public kk3(pk7 pk7Var, long j, Runnable runnable, e eVar, TLMethod_messages_editChatAdmin tLMethod_messages_editChatAdmin, bk7 bk7Var) {
        this.c = pk7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tLMethod_messages_editChatAdmin;
        this.g = bk7Var;
    }

    public kk3(o6b o6bVar, r11 r11Var, de deVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = o6bVar;
        this.e = r11Var;
        this.d = deVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
