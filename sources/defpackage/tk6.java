package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tk6 implements RequestDelegate {
    public final byte a;
    public final hl6 b;
    public final TLRPC.TL_chatInviteExported c;

    public tk6(hl6 hl6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = hl6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final hl6 hl6Var = this.b;
                hl6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hl6 hl6Var2 = hl6Var;
                        switch (b) {
                            case 0:
                                hl6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    hl6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = hl6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (hl6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        zk6 j0 = hl6Var2.j0();
                                        hl6Var2.k0.add(0, tL_chatInviteExported2);
                                        hl6Var2.l0(j0);
                                        ks2.v(null, 2131748863, e31.b0(hl6Var2), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = hl6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!hl6Var2.p0) {
                                            hl6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        zk6 j02 = hl6Var2.j0();
                                        if (hl6Var2.p0 && hl6Var2.f == pdc.h(hl6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (hl6Var2.e != null) {
                                            hl6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        hl6Var2.k0.add(0, tL_chatInviteExported2);
                                        hl6Var2.l0(j02);
                                    } else {
                                        hl6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = hl6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            hl6Var2.getMessagesStorage().x1(hl6Var2.d.invitesCount, hl6Var2.n);
                                        }
                                    }
                                    if (hl6Var2.getParentActivity() != null) {
                                        ks2.v(null, 2131748863, e31.b0(hl6Var2), 2131624080, 36);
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
                final hl6 hl6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hl6 hl6Var22 = hl6Var2;
                        switch (b) {
                            case 0:
                                hl6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    hl6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = hl6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (hl6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        zk6 j0 = hl6Var22.j0();
                                        hl6Var22.k0.add(0, tL_chatInviteExported22);
                                        hl6Var22.l0(j0);
                                        ks2.v(null, 2131748863, e31.b0(hl6Var22), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = hl6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!hl6Var22.p0) {
                                            hl6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        zk6 j02 = hl6Var22.j0();
                                        if (hl6Var22.p0 && hl6Var22.f == pdc.h(hl6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (hl6Var22.e != null) {
                                            hl6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        hl6Var22.k0.add(0, tL_chatInviteExported22);
                                        hl6Var22.l0(j02);
                                    } else {
                                        hl6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = hl6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            hl6Var22.getMessagesStorage().x1(hl6Var22.d.invitesCount, hl6Var22.n);
                                        }
                                    }
                                    if (hl6Var22.getParentActivity() != null) {
                                        ks2.v(null, 2131748863, e31.b0(hl6Var22), 2131624080, 36);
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
                hl6 hl6Var3 = this.b;
                hl6Var3.getClass();
                gl.d3(new di6(hl6Var3, tL_error, this.c, (byte) 2));
                return;
        }
    }
}
