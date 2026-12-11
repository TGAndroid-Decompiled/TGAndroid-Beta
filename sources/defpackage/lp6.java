package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lp6 implements RequestDelegate {
    public final byte a;
    public final zp6 b;
    public final TLRPC.TL_chatInviteExported c;

    public lp6(zp6 zp6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = zp6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final zp6 zp6Var = this.b;
                zp6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zp6 zp6Var2 = zp6Var;
                        switch (b) {
                            case 0:
                                zp6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    zp6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = zp6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (zp6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        rp6 m0 = zp6Var2.m0();
                                        zp6Var2.k0.add(0, tL_chatInviteExported2);
                                        zp6Var2.o0(m0);
                                        ku2.u(null, 2131748847, m41.b0(zp6Var2), 2131624081, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = zp6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!zp6Var2.p0) {
                                            zp6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        rp6 m02 = zp6Var2.m0();
                                        if (zp6Var2.p0 && zp6Var2.f == djc.h(zp6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (zp6Var2.e != null) {
                                            zp6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        zp6Var2.k0.add(0, tL_chatInviteExported2);
                                        zp6Var2.o0(m02);
                                    } else {
                                        zp6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = zp6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            zp6Var2.getMessagesStorage().y1(zp6Var2.d.invitesCount, zp6Var2.n);
                                        }
                                    }
                                    if (zp6Var2.getParentActivity() != null) {
                                        ku2.u(null, 2131748847, m41.b0(zp6Var2), 2131624081, 36);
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
                final zp6 zp6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zp6 zp6Var22 = zp6Var2;
                        switch (b) {
                            case 0:
                                zp6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    zp6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = zp6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (zp6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        rp6 m0 = zp6Var22.m0();
                                        zp6Var22.k0.add(0, tL_chatInviteExported22);
                                        zp6Var22.o0(m0);
                                        ku2.u(null, 2131748847, m41.b0(zp6Var22), 2131624081, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = zp6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!zp6Var22.p0) {
                                            zp6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        rp6 m02 = zp6Var22.m0();
                                        if (zp6Var22.p0 && zp6Var22.f == djc.h(zp6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (zp6Var22.e != null) {
                                            zp6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        zp6Var22.k0.add(0, tL_chatInviteExported22);
                                        zp6Var22.o0(m02);
                                    } else {
                                        zp6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = zp6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            zp6Var22.getMessagesStorage().y1(zp6Var22.d.invitesCount, zp6Var22.n);
                                        }
                                    }
                                    if (zp6Var22.getParentActivity() != null) {
                                        ku2.u(null, 2131748847, m41.b0(zp6Var22), 2131624081, 36);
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
                zp6 zp6Var3 = this.b;
                zp6Var3.getClass();
                am.f3(new vm6((byte) 3, zp6Var3, tL_error, this.c));
                return;
        }
    }
}
