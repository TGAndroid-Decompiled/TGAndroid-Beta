package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n05 extends m05 {
    public final o05 r;

    public n05(o05 o05Var, cyb cybVar) {
        super(cybVar);
        this.r = o05Var;
    }

    @Override
    public final void E() {
        String M0;
        o05 o05Var = this.r;
        String str = o05Var.R1;
        if ((str == null || str.isEmpty()) && o05Var.O1.to_id == -1) {
            M0 = ki6.M0(2131753321, null);
        } else {
            M0 = ki6.M0(2131753320, null);
        }
        new m41(o05Var.c, o05Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        o05 o05Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = o05Var.O1;
        e eVar = o05Var.n1;
        o05Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(gw1.da(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(gw1.da(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -si3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new gw1(bundle));
        }
    }
}
