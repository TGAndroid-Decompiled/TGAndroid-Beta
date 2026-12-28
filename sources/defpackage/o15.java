package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o15 extends n15 {
    public final p15 r;

    public o15(p15 p15Var, wie wieVar) {
        super(wieVar);
        this.r = p15Var;
    }

    @Override
    public final void E() {
        String M0;
        p15 p15Var = this.r;
        String str = p15Var.U1;
        if ((str == null || str.isEmpty()) && p15Var.R1.to_id == -1) {
            M0 = ki6.M0(2131753289, null);
        } else {
            M0 = ki6.M0(2131753288, null);
        }
        new u41(p15Var.c, p15Var.K0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        p15 p15Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = p15Var.R1;
        e eVar = p15Var.q1;
        p15Var.dismiss();
        if (tLObject instanceof tub) {
            eVar.presentFragment(yv1.ra(-((tub) tLObject).id));
        } else if (tLObject instanceof qzc) {
            eVar.presentFragment(yv1.ra(((qzc) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -fj3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new yv1(bundle));
        }
    }
}
