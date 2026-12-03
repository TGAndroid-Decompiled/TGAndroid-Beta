package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rw5 implements t96 {
    public final sw5 a;

    public rw5(sw5 sw5Var) {
        this.a = sw5Var;
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        ng1 ng1Var = this.a.a.c.Z1;
        if (ng1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            yg1 yg1Var = ng1Var.a;
            tL_channelAdminLogEvent.user_id = ygc.h(yg1Var.getAccountInstance().a).n;
            i = ((e) yg1Var).currentAccount;
            if (new u87(i, tL_channelAdminLogEvent, yg1Var.p0, yg1Var.o0, yg1Var.f, yg1Var.U, true).U >= 0) {
                yg1Var.O0();
                yg1Var.F.f();
                yg1Var.Y0();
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
