package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p55 extends o55 {
    public final q55 r;

    public p55(q55 q55Var, krd krdVar) {
        super(krdVar);
        this.r = q55Var;
    }

    @Override
    public final void E() {
        String M0;
        q55 q55Var = this.r;
        String str = q55Var.U1;
        if ((str == null || str.isEmpty()) && q55Var.R1.to_id == -1) {
            M0 = qo6.M0(2131753289, null);
        } else {
            M0 = qo6.M0(2131753288, null);
        }
        new x51(q55Var.c, q55Var.K0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        q55 q55Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = q55Var.R1;
        e eVar = q55Var.q1;
        q55Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(rx1.ra(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(rx1.ra(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -dm3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new rx1(bundle));
        }
    }
}
