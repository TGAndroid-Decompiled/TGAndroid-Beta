package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uz4 extends tz4 {
    public final vz4 r;

    public uz4(vz4 vz4Var, iwb iwbVar) {
        super(iwbVar);
        this.r = vz4Var;
    }

    @Override
    public final void E() {
        String M0;
        vz4 vz4Var = this.r;
        String str = vz4Var.R1;
        if ((str == null || str.isEmpty()) && vz4Var.O1.to_id == -1) {
            M0 = kh6.M0(2131753320, null);
        } else {
            M0 = kh6.M0(2131753319, null);
        }
        new m41(vz4Var.c, vz4Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        vz4 vz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = vz4Var.O1;
        e eVar = vz4Var.n1;
        vz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(kw1.ga(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(kw1.ga(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -gi3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new kw1(bundle));
        }
    }
}
