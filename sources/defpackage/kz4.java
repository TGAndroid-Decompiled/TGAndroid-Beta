package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
public final class kz4 implements zkc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public kz4(Object obj, long j, Object obj2, byte b) {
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
                ((hh) obj3).a(((qz4) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                z16 z16Var = (z16) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    xi7.s1(z16Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.f3(new u16(z16Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                bm.f3(new tb5(z16Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                return;
            case 2:
                xi7 xi7Var = (xi7) obj4;
                cr2 cr2Var = (cr2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    xi7Var.e3(0, j, true);
                }
                cr2Var.a(bool, tL_error2);
                return;
            case 3:
                xi7 xi7Var2 = (xi7) obj4;
                cr2 cr2Var2 = (cr2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    xi7Var2.e3(0, j, true);
                }
                cr2Var2.a(bool2, tL_error3);
                return;
            case 4:
                gn6 gn6Var = (gn6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((de) obj4).dismiss();
                if (tL_error4 != null) {
                    gn6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    gn6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                il9 il9Var = (il9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                k2b k2bVar = (k2b) obj;
                u11 u11Var = (u11) obj2;
                u11Var.d();
                s5b.u(il9Var.a, k2bVar.a).f(k2bVar.b, tL_starGiftUnique, this.b, null, true, new p(il9Var, u11Var, tL_starGiftUnique, (byte) 26));
                return;
            default:
                ((i7b) obj4).T0((sgc) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public kz4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
