package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ex5 implements ia6 {
    public final fx5 a;

    public ex5(fx5 fx5Var) {
        this.a = fx5Var;
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        sg1 sg1Var = this.a.a.c.Z1;
        if (sg1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            dh1 dh1Var = sg1Var.a;
            tL_channelAdminLogEvent.user_id = uic.h(dh1Var.getAccountInstance().a).n;
            i = ((e) dh1Var).currentAccount;
            if (new k97(i, tL_channelAdminLogEvent, dh1Var.p0, dh1Var.o0, dh1Var.f, dh1Var.U, true).U >= 0) {
                dh1Var.O0();
                dh1Var.F.f();
                dh1Var.Y0();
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
