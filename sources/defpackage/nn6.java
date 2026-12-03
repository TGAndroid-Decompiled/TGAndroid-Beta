package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nn6 implements RequestDelegate {
    public final byte a;
    public final bo6 b;
    public final TLRPC.TL_chatInviteExported c;

    public nn6(bo6 bo6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = bo6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final bo6 bo6Var = this.b;
                bo6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bo6 bo6Var2 = bo6Var;
                        switch (b) {
                            case 0:
                                bo6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    bo6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = bo6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (bo6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        tn6 l0 = bo6Var2.l0();
                                        bo6Var2.k0.add(0, tL_chatInviteExported2);
                                        bo6Var2.n0(l0);
                                        wt2.v(null, 2131748863, b41.b0(bo6Var2), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = bo6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!bo6Var2.p0) {
                                            bo6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        tn6 l02 = bo6Var2.l0();
                                        if (bo6Var2.p0 && bo6Var2.f == xgc.h(bo6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (bo6Var2.e != null) {
                                            bo6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        bo6Var2.k0.add(0, tL_chatInviteExported2);
                                        bo6Var2.n0(l02);
                                    } else {
                                        bo6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = bo6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            bo6Var2.getMessagesStorage().x1(bo6Var2.d.invitesCount, bo6Var2.n);
                                        }
                                    }
                                    if (bo6Var2.getParentActivity() != null) {
                                        wt2.v(null, 2131748863, b41.b0(bo6Var2), 2131624080, 36);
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
                final bo6 bo6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bo6 bo6Var22 = bo6Var2;
                        switch (b) {
                            case 0:
                                bo6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    bo6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = bo6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (bo6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        tn6 l0 = bo6Var22.l0();
                                        bo6Var22.k0.add(0, tL_chatInviteExported22);
                                        bo6Var22.n0(l0);
                                        wt2.v(null, 2131748863, b41.b0(bo6Var22), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = bo6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!bo6Var22.p0) {
                                            bo6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        tn6 l02 = bo6Var22.l0();
                                        if (bo6Var22.p0 && bo6Var22.f == xgc.h(bo6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (bo6Var22.e != null) {
                                            bo6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        bo6Var22.k0.add(0, tL_chatInviteExported22);
                                        bo6Var22.n0(l02);
                                    } else {
                                        bo6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = bo6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            bo6Var22.getMessagesStorage().x1(bo6Var22.d.invitesCount, bo6Var22.n);
                                        }
                                    }
                                    if (bo6Var22.getParentActivity() != null) {
                                        wt2.v(null, 2131748863, b41.b0(bo6Var22), 2131624080, 36);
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
                bo6 bo6Var3 = this.b;
                bo6Var3.getClass();
                ol.d3(new il6(bo6Var3, tL_error, this.c, (byte) 1));
                return;
        }
    }
}
