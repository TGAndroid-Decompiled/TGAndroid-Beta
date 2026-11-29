package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pu5 implements s76 {
    public final qu5 a;

    public pu5(qu5 qu5Var) {
        this.a = qu5Var;
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        lg1 lg1Var = this.a.a.c.d2;
        if (lg1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            wg1 wg1Var = lg1Var.a;
            tL_channelAdminLogEvent.user_id = aec.h(wg1Var.getAccountInstance().a).n;
            i = ((e) wg1Var).currentAccount;
            if (new s67(i, tL_channelAdminLogEvent, wg1Var.p0, wg1Var.o0, wg1Var.f, wg1Var.U, true).U >= 0) {
                wg1Var.O0();
                wg1Var.F.f();
                wg1Var.Y0();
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
