package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u55 extends t55 {
    public final v55 r;

    public u55(v55 v55Var, h8c h8cVar) {
        super(h8cVar);
        this.r = v55Var;
    }

    @Override
    public final void E() {
        String M0;
        v55 v55Var = this.r;
        String str = v55Var.U1;
        if ((str == null || str.isEmpty()) && v55Var.R1.to_id == -1) {
            M0 = xo6.M0(2131753289, null);
        } else {
            M0 = xo6.M0(2131753288, null);
        }
        new d61(v55Var.c, v55Var.K0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        v55 v55Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = v55Var.R1;
        e eVar = v55Var.q1;
        v55Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(yx1.na(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(yx1.na(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -km3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new yx1(bundle));
        }
    }
}
