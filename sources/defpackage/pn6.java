package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pn6 implements RequestDelegate {
    public final byte a;
    public final do6 b;
    public final TLRPC.TL_chatInviteExported c;

    public pn6(do6 do6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = do6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final do6 do6Var = this.b;
                do6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        do6 do6Var2 = do6Var;
                        switch (b) {
                            case 0:
                                do6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    do6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = do6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (do6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        vn6 l0 = do6Var2.l0();
                                        do6Var2.k0.add(0, tL_chatInviteExported2);
                                        do6Var2.n0(l0);
                                        zt2.v(null, 2131748863, c41.b0(do6Var2), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = do6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!do6Var2.p0) {
                                            do6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        vn6 l02 = do6Var2.l0();
                                        if (do6Var2.p0 && do6Var2.f == ygc.h(do6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (do6Var2.e != null) {
                                            do6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        do6Var2.k0.add(0, tL_chatInviteExported2);
                                        do6Var2.n0(l02);
                                    } else {
                                        do6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = do6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            do6Var2.getMessagesStorage().y1(do6Var2.d.invitesCount, do6Var2.n);
                                        }
                                    }
                                    if (do6Var2.getParentActivity() != null) {
                                        zt2.v(null, 2131748863, c41.b0(do6Var2), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                final do6 do6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        do6 do6Var22 = do6Var2;
                        switch (b) {
                            case 0:
                                do6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    do6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = do6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (do6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        vn6 l0 = do6Var22.l0();
                                        do6Var22.k0.add(0, tL_chatInviteExported22);
                                        do6Var22.n0(l0);
                                        zt2.v(null, 2131748863, c41.b0(do6Var22), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = do6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!do6Var22.p0) {
                                            do6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        vn6 l02 = do6Var22.l0();
                                        if (do6Var22.p0 && do6Var22.f == ygc.h(do6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (do6Var22.e != null) {
                                            do6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        do6Var22.k0.add(0, tL_chatInviteExported22);
                                        do6Var22.n0(l02);
                                    } else {
                                        do6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = do6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            do6Var22.getMessagesStorage().y1(do6Var22.d.invitesCount, do6Var22.n);
                                        }
                                    }
                                    if (do6Var22.getParentActivity() != null) {
                                        zt2.v(null, 2131748863, c41.b0(do6Var22), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                do6 do6Var3 = this.b;
                do6Var3.getClass();
                pl.e3(new kl6(do6Var3, tL_error, this.c, (byte) 1));
                return;
        }
    }
}
