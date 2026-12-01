package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class um6 implements RequestDelegate {
    public final byte a;
    public final in6 b;
    public final TLRPC.TL_chatInviteExported c;

    public um6(in6 in6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = in6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final in6 in6Var = this.b;
                in6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        in6 in6Var2 = in6Var;
                        switch (b) {
                            case 0:
                                in6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    in6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = in6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (in6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        an6 l0 = in6Var2.l0();
                                        in6Var2.k0.add(0, tL_chatInviteExported2);
                                        in6Var2.n0(l0);
                                        et2.u(null, 2131748863, p31.b0(in6Var2), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = in6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!in6Var2.p0) {
                                            in6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        an6 l02 = in6Var2.l0();
                                        if (in6Var2.p0 && in6Var2.f == dgc.h(in6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (in6Var2.e != null) {
                                            in6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        in6Var2.k0.add(0, tL_chatInviteExported2);
                                        in6Var2.n0(l02);
                                    } else {
                                        in6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = in6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            in6Var2.getMessagesStorage().x1(in6Var2.d.invitesCount, in6Var2.n);
                                        }
                                    }
                                    if (in6Var2.getParentActivity() != null) {
                                        et2.u(null, 2131748863, p31.b0(in6Var2), 2131624080, 36);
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
                final in6 in6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        in6 in6Var22 = in6Var2;
                        switch (b) {
                            case 0:
                                in6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    in6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = in6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (in6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        an6 l0 = in6Var22.l0();
                                        in6Var22.k0.add(0, tL_chatInviteExported22);
                                        in6Var22.n0(l0);
                                        et2.u(null, 2131748863, p31.b0(in6Var22), 2131624080, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = in6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!in6Var22.p0) {
                                            in6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        an6 l02 = in6Var22.l0();
                                        if (in6Var22.p0 && in6Var22.f == dgc.h(in6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (in6Var22.e != null) {
                                            in6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        in6Var22.k0.add(0, tL_chatInviteExported22);
                                        in6Var22.n0(l02);
                                    } else {
                                        in6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = in6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            in6Var22.getMessagesStorage().x1(in6Var22.d.invitesCount, in6Var22.n);
                                        }
                                    }
                                    if (in6Var22.getParentActivity() != null) {
                                        et2.u(null, 2131748863, p31.b0(in6Var22), 2131624080, 36);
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
                in6 in6Var3 = this.b;
                in6Var3.getClass();
                gl.d3(new ok6(in6Var3, tL_error, this.c, (byte) 1));
                return;
        }
    }
}
