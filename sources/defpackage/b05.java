package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
public final class b05 implements vmc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public b05(Object obj, long j, Object obj2, byte b) {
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
                ((hh) obj3).a(((h05) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                y26 y26Var = (y26) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    oj7.s1(y26Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.f3(new t26(y26Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                bm.f3(new kb5(y26Var, tL_error, updates, tL_messages_importChatInvite, (byte) 9));
                return;
            case 2:
                oj7 oj7Var = (oj7) obj4;
                nr2 nr2Var = (nr2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    oj7Var.e3(0, j, true);
                }
                nr2Var.a(bool, tL_error2);
                return;
            case 3:
                oj7 oj7Var2 = (oj7) obj4;
                nr2 nr2Var2 = (nr2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    oj7Var2.e3(0, j, true);
                }
                nr2Var2.a(bool2, tL_error3);
                return;
            case 4:
                go6 go6Var = (go6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((de) obj4).dismiss();
                if (tL_error4 != null) {
                    go6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    go6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                jm9 jm9Var = (jm9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                x3b x3bVar = (x3b) obj;
                u11 u11Var = (u11) obj2;
                u11Var.d();
                g7b.u(jm9Var.a, x3bVar.a).f(x3bVar.b, tL_starGiftUnique, this.b, null, true, new p(jm9Var, u11Var, tL_starGiftUnique, (byte) 26));
                return;
            default:
                ((x8b) obj4).T0((kic) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public b05(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
