package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class on6 implements RequestDelegate {
    public final byte a;
    public final co6 b;
    public final TLRPC.TL_chatInviteExported c;

    public on6(co6 co6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = co6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final co6 co6Var = this.b;
                co6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        co6 co6Var2 = co6Var;
                        switch (b) {
                            case 0:
                                co6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    co6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = co6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (co6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        un6 l0 = co6Var2.l0();
                                        co6Var2.k0.add(0, tL_chatInviteExported2);
                                        co6Var2.n0(l0);
                                        wt2.v(null, 2131748863, b41.b0(co6Var2), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = co6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!co6Var2.p0) {
                                            co6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        un6 l02 = co6Var2.l0();
                                        if (co6Var2.p0 && co6Var2.f == ygc.h(co6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (co6Var2.e != null) {
                                            co6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        co6Var2.k0.add(0, tL_chatInviteExported2);
                                        co6Var2.n0(l02);
                                    } else {
                                        co6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = co6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            co6Var2.getMessagesStorage().x1(co6Var2.d.invitesCount, co6Var2.n);
                                        }
                                    }
                                    if (co6Var2.getParentActivity() != null) {
                                        wt2.v(null, 2131748863, b41.b0(co6Var2), 2131624080, 36);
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
                final co6 co6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        co6 co6Var22 = co6Var2;
                        switch (b) {
                            case 0:
                                co6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    co6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = co6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (co6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        un6 l0 = co6Var22.l0();
                                        co6Var22.k0.add(0, tL_chatInviteExported22);
                                        co6Var22.n0(l0);
                                        wt2.v(null, 2131748863, b41.b0(co6Var22), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = co6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!co6Var22.p0) {
                                            co6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        un6 l02 = co6Var22.l0();
                                        if (co6Var22.p0 && co6Var22.f == ygc.h(co6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (co6Var22.e != null) {
                                            co6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        co6Var22.k0.add(0, tL_chatInviteExported22);
                                        co6Var22.n0(l02);
                                    } else {
                                        co6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = co6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            co6Var22.getMessagesStorage().x1(co6Var22.d.invitesCount, co6Var22.n);
                                        }
                                    }
                                    if (co6Var22.getParentActivity() != null) {
                                        wt2.v(null, 2131748863, b41.b0(co6Var22), 2131624080, 36);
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
                co6 co6Var3 = this.b;
                co6Var3.getClass();
                ol.d3(new jl6(co6Var3, tL_error, this.c, (byte) 1));
                return;
        }
    }
}
