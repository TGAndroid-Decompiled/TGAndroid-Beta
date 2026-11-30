package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
public final class fw4 implements zec {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public fw4(Object obj, long j, Object obj2, byte b) {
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
                ((mg) obj3).a(((lw4) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                kx5 kx5Var = (kx5) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    ce7.s1(kx5Var.a).Y3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    gl.d3(new fx5(kx5Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                gl.d3(new d75(kx5Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                return;
            case 2:
                ce7 ce7Var = (ce7) obj4;
                lp2 lp2Var = (lp2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    ce7Var.e3(0, j, true);
                }
                lp2Var.a(bool, tL_error2);
                return;
            case 3:
                ce7 ce7Var2 = (ce7) obj4;
                lp2 lp2Var2 = (lp2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    ce7Var2.e3(0, j, true);
                }
                lp2Var2.a(bool2, tL_error3);
                return;
            case 4:
                ni6 ni6Var = (ni6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((hd) obj4).dismiss();
                if (tL_error4 != null) {
                    ni6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    ni6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                wf9 wf9Var = (wf9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                nwa nwaVar = (nwa) obj;
                m01 m01Var = (m01) obj2;
                m01Var.d();
                wza.u(wf9Var.a, nwaVar.a).f(nwaVar.b, tL_starGiftUnique, this.b, null, true, new p(wf9Var, m01Var, tL_starGiftUnique, (byte) 26));
                return;
            default:
                ((n1b) obj4).Z0((tac) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public fw4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
