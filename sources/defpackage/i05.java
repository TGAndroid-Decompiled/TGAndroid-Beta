package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i05 extends h05 {
    public final j05 r;

    public i05(j05 j05Var, rxb rxbVar) {
        super(rxbVar);
        this.r = j05Var;
    }

    @Override
    public final void E() {
        String M0;
        j05 j05Var = this.r;
        String str = j05Var.R1;
        if ((str == null || str.isEmpty()) && j05Var.O1.to_id == -1) {
            M0 = fi6.M0(2131753321, null);
        } else {
            M0 = fi6.M0(2131753320, null);
        }
        new m41(j05Var.c, j05Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        j05 j05Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = j05Var.O1;
        e eVar = j05Var.n1;
        j05Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(gw1.da(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(gw1.da(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -ri3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new gw1(bundle));
        }
    }
}
