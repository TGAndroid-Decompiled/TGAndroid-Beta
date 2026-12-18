package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k46 implements sh6 {
    public final l46 a;

    public k46(l46 l46Var) {
        this.a = l46Var;
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        sh1 sh1Var = this.a.a.c.c2;
        if (sh1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            ci1 ci1Var = sh1Var.a;
            tL_channelAdminLogEvent.user_id = ztc.h(ci1Var.getAccountInstance().a).n;
            i = ((e) ci1Var).currentAccount;
            if (new ug7(i, tL_channelAdminLogEvent, ci1Var.s0, ci1Var.r0, ci1Var.f, ci1Var.X, true).U != ed2.y) {
                ci1Var.W0();
                ci1Var.I.f();
                ci1Var.g1();
            }
        }
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override
    public final void c(TLObject tLObject) {
    }
}
