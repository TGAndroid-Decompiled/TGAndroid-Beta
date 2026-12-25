package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
public final class e55 implements vwc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public e55(Object obj, long j, Object obj2, byte b) {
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
                ((ii) obj3).a(((k55) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                i96 i96Var = (i96) obj4;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    cq7.w1(i96Var.a).e4(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new d96(i96Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                cn.g3(new ti5(i96Var, tL_error, updates, tLMethod_messages_importChatInvite, (byte) 7));
                return;
            case 2:
                cq7 cq7Var = (cq7) obj4;
                tt2 tt2Var = (tt2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    cq7Var.j3(0, j, true);
                }
                tt2Var.a(bool, tL_error2);
                return;
            case 3:
                cq7 cq7Var2 = (cq7) obj4;
                tt2 tt2Var2 = (tt2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    cq7Var2.j3(0, j, true);
                }
                tt2Var2.a(bool2, tL_error3);
                return;
            case 4:
                uu6 uu6Var = (uu6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ef) obj4).dismiss();
                if (tL_error4 != null) {
                    uu6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    uu6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                yt9 yt9Var = (yt9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                qcb qcbVar = (qcb) obj;
                j31 j31Var = (j31) obj2;
                j31Var.d();
                zfb.u(yt9Var.a, qcbVar.a).f(qcbVar.b, tL_starGiftUnique, this.b, null, true, new o(yt9Var, j31Var, tL_starGiftUnique, (byte) 27));
                return;
            default:
                ((ohb) obj4).U0((yrc) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public e55(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
