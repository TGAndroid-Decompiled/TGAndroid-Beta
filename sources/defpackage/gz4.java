package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
public final class gz4 implements fkc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public gz4(Object obj, long j, Object obj2, byte b) {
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
                ((bh) obj3).a(((mz4) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                v06 v06Var = (v06) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    qh7.s1(v06Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    ul.e3(new q06(v06Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                ul.e3(new oa5(v06Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                return;
            case 2:
                qh7 qh7Var = (qh7) obj4;
                xq2 xq2Var = (xq2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    qh7Var.e3(0, j, true);
                }
                xq2Var.a(bool, tL_error2);
                return;
            case 3:
                qh7 qh7Var2 = (qh7) obj4;
                xq2 xq2Var2 = (xq2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    qh7Var2.e3(0, j, true);
                }
                xq2Var2.a(bool2, tL_error3);
                return;
            case 4:
                am6 am6Var = (am6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((wd) obj4).dismiss();
                if (tL_error4 != null) {
                    am6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    am6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                ok9 ok9Var = (ok9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                p1b p1bVar = (p1b) obj;
                p11 p11Var = (p11) obj2;
                p11Var.d();
                x4b.u(ok9Var.a, p1bVar.a).f(p1bVar.b, tL_starGiftUnique, this.b, null, true, new p(ok9Var, p11Var, tL_starGiftUnique, (byte) 26));
                return;
            default:
                ((m6b) obj4).T0((yfc) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public gz4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
