package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kq6 implements RequestDelegate {
    public final byte a;
    public final yq6 b;
    public final TLRPC.TL_chatInviteExported c;

    public kq6(yq6 yq6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = yq6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final yq6 yq6Var = this.b;
                yq6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        yq6 yq6Var2 = yq6Var;
                        switch (b) {
                            case 0:
                                yq6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    yq6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = yq6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (yq6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        qq6 m0 = yq6Var2.m0();
                                        yq6Var2.k0.add(0, tL_chatInviteExported2);
                                        yq6Var2.o0(m0);
                                        zu2.u(null, 2131748838, m41.b0(yq6Var2), 2131624081, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = yq6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!yq6Var2.p0) {
                                            yq6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        qq6 m02 = yq6Var2.m0();
                                        if (yq6Var2.p0 && yq6Var2.f == ilc.h(yq6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (yq6Var2.e != null) {
                                            yq6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        yq6Var2.k0.add(0, tL_chatInviteExported2);
                                        yq6Var2.o0(m02);
                                    } else {
                                        yq6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = yq6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            yq6Var2.getMessagesStorage().A1(yq6Var2.d.invitesCount, yq6Var2.n);
                                        }
                                    }
                                    if (yq6Var2.getParentActivity() != null) {
                                        zu2.u(null, 2131748838, m41.b0(yq6Var2), 2131624081, 36);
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
                final yq6 yq6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        yq6 yq6Var22 = yq6Var2;
                        switch (b) {
                            case 0:
                                yq6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    yq6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = yq6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (yq6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        qq6 m0 = yq6Var22.m0();
                                        yq6Var22.k0.add(0, tL_chatInviteExported22);
                                        yq6Var22.o0(m0);
                                        zu2.u(null, 2131748838, m41.b0(yq6Var22), 2131624081, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = yq6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!yq6Var22.p0) {
                                            yq6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        qq6 m02 = yq6Var22.m0();
                                        if (yq6Var22.p0 && yq6Var22.f == ilc.h(yq6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (yq6Var22.e != null) {
                                            yq6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        yq6Var22.k0.add(0, tL_chatInviteExported22);
                                        yq6Var22.o0(m02);
                                    } else {
                                        yq6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = yq6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            yq6Var22.getMessagesStorage().A1(yq6Var22.d.invitesCount, yq6Var22.n);
                                        }
                                    }
                                    if (yq6Var22.getParentActivity() != null) {
                                        zu2.u(null, 2131748838, m41.b0(yq6Var22), 2131624081, 36);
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
                yq6 yq6Var3 = this.b;
                yq6Var3.getClass();
                bm.f3(new wn6((byte) 3, yq6Var3, tL_error, this.c));
                return;
        }
    }
}
