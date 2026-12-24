package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
public final class f05 implements vpc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public f05(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                ((hh) obj3).a(((l05) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                j36 j36Var = (j36) obj4;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    pk7.u1(j36Var.a).b4(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.g3(new e36(j36Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                bm.g3(new hd5(j36Var, tL_error, updates, tLMethod_messages_importChatInvite, (byte) 7));
                return;
            case 2:
                pk7 pk7Var = (pk7) obj4;
                lr2 lr2Var = (lr2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    pk7Var.g3(0, j, true);
                }
                lr2Var.a(bool, tL_error2);
                return;
            case 3:
                pk7 pk7Var2 = (pk7) obj4;
                lr2 lr2Var2 = (lr2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    pk7Var2.g3(0, j, true);
                }
                lr2Var2.a(bool2, tL_error3);
                return;
            case 4:
                to6 to6Var = (to6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((de) obj4).dismiss();
                if (tL_error4 != null) {
                    to6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    to6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                go9 go9Var = (go9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                r5b r5bVar = (r5b) obj;
                r11 r11Var = (r11) obj2;
                r11Var.d();
                a9b.u(go9Var.a, r5bVar.a).f(r5bVar.b, tL_starGiftUnique, this.b, null, true, new p(go9Var, r11Var, tL_starGiftUnique, (byte) 27));
                return;
            default:
                ((qab) obj4).U0((ykc) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public f05(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
