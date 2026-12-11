package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gy5 implements nb6 {
    public final hy5 a;

    public gy5(hy5 hy5Var) {
        this.a = hy5Var;
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        ug1 ug1Var = this.a.a.c.Z1;
        if (ug1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            fh1 fh1Var = ug1Var.a;
            tL_channelAdminLogEvent.user_id = djc.h(fh1Var.getAccountInstance().a).n;
            i = ((e) fh1Var).currentAccount;
            if (new ca7(i, tL_channelAdminLogEvent, fh1Var.p0, fh1Var.o0, fh1Var.f, fh1Var.U, true).U >= 0) {
                fh1Var.P0();
                fh1Var.F.f();
                fh1Var.Z0();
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
