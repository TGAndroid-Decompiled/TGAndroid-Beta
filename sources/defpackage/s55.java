package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class s55 extends r55 {
    public final t55 r;

    public s55(t55 t55Var, z6c z6cVar) {
        super(z6cVar);
        this.r = t55Var;
    }

    @Override
    public final void E() {
        String M0;
        t55 t55Var = this.r;
        String str = t55Var.U1;
        if ((str == null || str.isEmpty()) && t55Var.R1.to_id == -1) {
            M0 = uo6.M0(2131753289, null);
        } else {
            M0 = uo6.M0(2131753288, null);
        }
        new b61(t55Var.c, t55Var.K0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        t55 t55Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = t55Var.R1;
        e eVar = t55Var.q1;
        t55Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(wx1.oa(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(wx1.oa(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -im3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new wx1(bundle));
        }
    }
}
