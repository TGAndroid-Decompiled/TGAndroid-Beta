package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q56 implements zi6 {
    public final r56 a;

    public q56(r56 r56Var) {
        this.a = r56Var;
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        oi1 oi1Var = this.a.a.c.c2;
        if (oi1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            yi1 yi1Var = oi1Var.a;
            tL_channelAdminLogEvent.user_id = yuc.h(yi1Var.getAccountInstance().a).n;
            i = ((e) yi1Var).currentAccount;
            if (new qh7(i, tL_channelAdminLogEvent, yi1Var.s0, yi1Var.r0, yi1Var.f, yi1Var.X, true).U != ee2.y) {
                yi1Var.W0();
                yi1Var.I.f();
                yi1Var.g1();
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
