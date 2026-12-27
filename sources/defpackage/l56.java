package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l56 implements vi6 {
    public final m56 a;

    public l56(m56 m56Var) {
        this.a = m56Var;
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        ki1 ki1Var = this.a.a.c.c2;
        if (ki1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            ui1 ui1Var = ki1Var.a;
            tL_channelAdminLogEvent.user_id = mfe.h(ui1Var.getAccountInstance().a).n;
            i = ((e) ui1Var).currentAccount;
            if (new vh7(i, tL_channelAdminLogEvent, ui1Var.s0, ui1Var.r0, ui1Var.f, ui1Var.X, true).U != xd2.y) {
                ui1Var.W0();
                ui1Var.I.f();
                ui1Var.g1();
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
