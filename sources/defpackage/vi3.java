package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class vi3 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final jr7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public vi3(yk3 yk3Var, hd hdVar, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.c = yk3Var;
        this.d = hdVar;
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
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                gl.d3(new ji3((yk3) jr7Var, (hd) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (TLRPC.TL_messages_checkHistoryImportPeer) obj));
                return;
            case 1:
                fg7 fg7Var = (fg7) jr7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin = (TLRPC.TL_messages_editChatAdmin) tLObject2;
                rf7 rf7Var = (rf7) obj;
                if (tL_error == null) {
                    gl.e3(new vd7(fg7Var, this.b, runnable, (byte) 1), 1000L);
                    return;
                }
                gl.d3(new yc7(fg7Var, tL_error, eVar, tL_messages_editChatAdmin, (byte) 3));
                if (rf7Var != null) {
                    gl.d3(new yd7(rf7Var, tL_error, (byte) 1));
                    return;
                }
                return;
            default:
                wza wzaVar = (wza) jr7Var;
                wzaVar.getClass();
                gl.d3(new ji3(wzaVar, (x01) obj3, (hd) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public vi3(fg7 fg7Var, long j, Runnable runnable, e eVar, TLRPC.TL_messages_editChatAdmin tL_messages_editChatAdmin, rf7 rf7Var) {
        this.c = fg7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = tL_messages_editChatAdmin;
        this.g = rf7Var;
    }

    public vi3(wza wzaVar, x01 x01Var, hd hdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = wzaVar;
        this.e = x01Var;
        this.d = hdVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
