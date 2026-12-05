package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
public final class az4 implements yjc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public az4(Object obj, long j, Object obj2, byte b) {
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
                ((vg) obj3).a(((gz4) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                q06 q06Var = (q06) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    kh7.s1(q06Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    pl.e3(new l06(q06Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                pl.e3(new ia5(q06Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                return;
            case 2:
                kh7 kh7Var = (kh7) obj4;
                tq2 tq2Var = (tq2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    kh7Var.e3(0, j, true);
                }
                tq2Var.a(bool, tL_error2);
                return;
            case 3:
                kh7 kh7Var2 = (kh7) obj4;
                tq2 tq2Var2 = (tq2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    kh7Var2.e3(0, j, true);
                }
                tq2Var2.a(bool2, tL_error3);
                return;
            case 4:
                vl6 vl6Var = (vl6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((qd) obj4).dismiss();
                if (tL_error4 != null) {
                    vl6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    vl6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                dk9 dk9Var = (dk9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                g1b g1bVar = (g1b) obj;
                k11 k11Var = (k11) obj2;
                k11Var.d();
                o4b.u(dk9Var.a, g1bVar.a).f(g1bVar.b, tL_starGiftUnique, this.b, null, true, new p(dk9Var, k11Var, tL_starGiftUnique, (byte) 26));
                return;
            default:
                ((d6b) obj4).T0((rfc) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public az4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
