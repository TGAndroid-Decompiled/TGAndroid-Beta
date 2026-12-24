package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t05 extends s05 {
    public final u05 r;

    public t05(u05 u05Var, k0c k0cVar) {
        super(k0cVar);
        this.r = u05Var;
    }

    @Override
    public final void E() {
        String M0;
        u05 u05Var = this.r;
        String str = u05Var.R1;
        if ((str == null || str.isEmpty()) && u05Var.O1.to_id == -1) {
            M0 = wi6.M0(2131753321, null);
        } else {
            M0 = wi6.M0(2131753320, null);
        }
        new j41(u05Var.c, u05Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        u05 u05Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = u05Var.O1;
        e eVar = u05Var.n1;
        u05Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(zv1.fa(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(zv1.fa(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -qi3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new zv1(bundle));
        }
    }
}
