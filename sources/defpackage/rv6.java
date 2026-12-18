package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rv6 implements RequestDelegate {
    public final byte a;
    public final fw6 b;
    public final TLRPC.TL_chatInviteExported c;

    public rv6(fw6 fw6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = fw6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fw6 fw6Var = this.b;
                fw6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fw6 fw6Var2 = fw6Var;
                        switch (b) {
                            case 0:
                                fw6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    fw6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = fw6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (fw6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        xv6 s0 = fw6Var2.s0();
                                        fw6Var2.n0.add(0, tL_chatInviteExported2);
                                        fw6Var2.u0(s0);
                                        xv2.v(null, 2131748802, d51.b0(fw6Var2), 2131624097, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = fw6Var2.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!fw6Var2.s0) {
                                            fw6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        xv6 s02 = fw6Var2.s0();
                                        if (fw6Var2.s0 && fw6Var2.f == ztc.h(fw6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (fw6Var2.e != null) {
                                            fw6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        fw6Var2.n0.add(0, tL_chatInviteExported2);
                                        fw6Var2.u0(s02);
                                    } else {
                                        fw6Var2.w0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = fw6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            fw6Var2.getMessagesStorage().A1(fw6Var2.d.invitesCount, fw6Var2.n);
                                        }
                                    }
                                    if (fw6Var2.getParentActivity() != null) {
                                        xv2.v(null, 2131748802, d51.b0(fw6Var2), 2131624097, 36);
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
                final fw6 fw6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fw6 fw6Var22 = fw6Var2;
                        switch (b) {
                            case 0:
                                fw6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    fw6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = fw6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (fw6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        xv6 s0 = fw6Var22.s0();
                                        fw6Var22.n0.add(0, tL_chatInviteExported22);
                                        fw6Var22.u0(s0);
                                        xv2.v(null, 2131748802, d51.b0(fw6Var22), 2131624097, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = fw6Var22.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!fw6Var22.s0) {
                                            fw6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        xv6 s02 = fw6Var22.s0();
                                        if (fw6Var22.s0 && fw6Var22.f == ztc.h(fw6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (fw6Var22.e != null) {
                                            fw6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        fw6Var22.n0.add(0, tL_chatInviteExported22);
                                        fw6Var22.u0(s02);
                                    } else {
                                        fw6Var22.w0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = fw6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            fw6Var22.getMessagesStorage().A1(fw6Var22.d.invitesCount, fw6Var22.n);
                                        }
                                    }
                                    if (fw6Var22.getParentActivity() != null) {
                                        xv2.v(null, 2131748802, d51.b0(fw6Var22), 2131624097, 36);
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
                fw6 fw6Var3 = this.b;
                fw6Var3.getClass();
                cm.f3(new qs6((Object) fw6Var3, (Object) tL_error, (Object) this.c, (byte) 4));
                return;
        }
    }
}
