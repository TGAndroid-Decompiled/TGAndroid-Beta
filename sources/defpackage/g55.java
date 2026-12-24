package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
public final class g55 implements dyc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public g55(Object obj, long j, Object obj2, byte b) {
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
                ((ii) obj3).a(((m55) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                l96 l96Var = (l96) obj4;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    pq7.v1(l96Var.a).d4(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new g96(l96Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                cn.g3(new xi5(l96Var, tL_error, updates, tLMethod_messages_importChatInvite, (byte) 7));
                return;
            case 2:
                pq7 pq7Var = (pq7) obj4;
                vt2 vt2Var = (vt2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    pq7Var.i3(0, j, true);
                }
                vt2Var.a(bool, tL_error2);
                return;
            case 3:
                pq7 pq7Var2 = (pq7) obj4;
                vt2 vt2Var2 = (vt2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    pq7Var2.i3(0, j, true);
                }
                vt2Var2.a(bool2, tL_error3);
                return;
            case 4:
                xu6 xu6Var = (xu6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ef) obj4).dismiss();
                if (tL_error4 != null) {
                    xu6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    xu6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                yu9 yu9Var = (yu9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                pdb pdbVar = (pdb) obj;
                l31 l31Var = (l31) obj2;
                l31Var.d();
                ygb.u(yu9Var.a, pdbVar.a).f(pdbVar.b, tL_starGiftUnique, this.b, null, true, new o(yu9Var, l31Var, tL_starGiftUnique, (byte) 27));
                return;
            default:
                ((nib) obj4).U0((htc) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public g55(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
