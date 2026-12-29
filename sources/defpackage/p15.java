package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p15 extends o15 {
    public final q15 r;

    public p15(q15 q15Var, ule uleVar) {
        super(uleVar);
        this.r = q15Var;
    }

    @Override
    public final void E() {
        String M0;
        q15 q15Var = this.r;
        String str = q15Var.U1;
        if ((str == null || str.isEmpty()) && q15Var.R1.to_id == -1) {
            M0 = fj6.M0(2131753289, null);
        } else {
            M0 = fj6.M0(2131753288, null);
        }
        new v41(q15Var.c, q15Var.K0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        q15 q15Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = q15Var.R1;
        e eVar = q15Var.q1;
        q15Var.dismiss();
        if (tLObject instanceof bxb) {
            eVar.presentFragment(yv1.ra(-((bxb) tLObject).id));
        } else if (tLObject instanceof k2d) {
            eVar.presentFragment(yv1.ra(((k2d) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -gj3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new yv1(bundle));
        }
    }
}
