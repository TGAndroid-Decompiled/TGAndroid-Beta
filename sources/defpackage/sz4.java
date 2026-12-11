package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sz4 extends rz4 {
    public final tz4 r;

    public sz4(tz4 tz4Var, ewb ewbVar) {
        super(ewbVar);
        this.r = tz4Var;
    }

    @Override
    public final void E() {
        String M0;
        tz4 tz4Var = this.r;
        String str = tz4Var.R1;
        if ((str == null || str.isEmpty()) && tz4Var.O1.to_id == -1) {
            M0 = jh6.M0(2131753321, null);
        } else {
            M0 = jh6.M0(2131753320, null);
        }
        new m41(tz4Var.c, tz4Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        tz4 tz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = tz4Var.O1;
        e eVar = tz4Var.n1;
        tz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(hw1.ha(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(hw1.ha(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -fi3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new hw1(bundle));
        }
    }
}
