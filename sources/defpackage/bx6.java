package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bx6 implements RequestDelegate {
    public final byte a;
    public final qx6 b;
    public final TLRPC.TL_chatInviteExported c;

    public bx6(qx6 qx6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = qx6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final qx6 qx6Var = this.b;
                qx6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qx6 qx6Var2 = qx6Var;
                        switch (b) {
                            case 0:
                                qx6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    qx6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = qx6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (qx6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        hx6 s0 = qx6Var2.s0();
                                        qx6Var2.n0.add(0, tL_chatInviteExported2);
                                        qx6Var2.u0(s0);
                                        ax2.v(null, 2131748756, d61.b0(qx6Var2), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = qx6Var2.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!qx6Var2.s0) {
                                            qx6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        hx6 s02 = qx6Var2.s0();
                                        if (qx6Var2.s0 && qx6Var2.f == hwc.h(qx6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (qx6Var2.e != null) {
                                            qx6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        qx6Var2.n0.add(0, tL_chatInviteExported2);
                                        qx6Var2.u0(s02);
                                    } else {
                                        qx6Var2.w0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = qx6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            qx6Var2.getMessagesStorage().A1(qx6Var2.d.invitesCount, qx6Var2.n);
                                        }
                                    }
                                    if (qx6Var2.getParentActivity() != null) {
                                        ax2.v(null, 2131748756, d61.b0(qx6Var2), 2131624098, 36);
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
                final qx6 qx6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qx6 qx6Var22 = qx6Var2;
                        switch (b) {
                            case 0:
                                qx6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    qx6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = qx6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (qx6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        hx6 s0 = qx6Var22.s0();
                                        qx6Var22.n0.add(0, tL_chatInviteExported22);
                                        qx6Var22.u0(s0);
                                        ax2.v(null, 2131748756, d61.b0(qx6Var22), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = qx6Var22.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!qx6Var22.s0) {
                                            qx6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        hx6 s02 = qx6Var22.s0();
                                        if (qx6Var22.s0 && qx6Var22.f == hwc.h(qx6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (qx6Var22.e != null) {
                                            qx6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        qx6Var22.n0.add(0, tL_chatInviteExported22);
                                        qx6Var22.u0(s02);
                                    } else {
                                        qx6Var22.w0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = qx6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            qx6Var22.getMessagesStorage().A1(qx6Var22.d.invitesCount, qx6Var22.n);
                                        }
                                    }
                                    if (qx6Var22.getParentActivity() != null) {
                                        ax2.v(null, 2131748756, d61.b0(qx6Var22), 2131624098, 36);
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
                qx6 qx6Var3 = this.b;
                qx6Var3.getClass();
                cn.g3(new yt6(qx6Var3, tL_error, this.c, (byte) 7));
                return;
        }
    }
}
