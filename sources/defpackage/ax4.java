package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
public final class ax4 implements kfc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public ax4(Object obj, long j, Object obj2, byte b) {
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
                ((nh) obj3).a(((gx4) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                fy5 fy5Var = (fy5) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    ye7.t1(fy5Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    hm.c3(new ay5(fy5Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                hm.c3(new y75(fy5Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                return;
            case 2:
                ye7 ye7Var = (ye7) obj4;
                iq2 iq2Var = (iq2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    ye7Var.f3(0, j, true);
                }
                iq2Var.a(bool, tL_error2);
                return;
            case 3:
                ye7 ye7Var2 = (ye7) obj4;
                iq2 iq2Var2 = (iq2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    ye7Var2.f3(0, j, true);
                }
                iq2Var2.a(bool2, tL_error3);
                return;
            case 4:
                kj6 kj6Var = (kj6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ie) obj4).dismiss();
                if (tL_error4 != null) {
                    kj6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    kj6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                gg9 gg9Var = (gg9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                vwa vwaVar = (vwa) obj;
                l11 l11Var = (l11) obj2;
                l11Var.d();
                e0b.u(gg9Var.a, vwaVar.a).f(vwaVar.b, tL_starGiftUnique, this.b, null, true, new p(gg9Var, l11Var, tL_starGiftUnique, (byte) 25));
                return;
            default:
                ((t1b) obj4).Z0((ebc) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public ax4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
