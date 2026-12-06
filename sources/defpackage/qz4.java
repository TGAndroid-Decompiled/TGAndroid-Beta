package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qz4 extends pz4 {
    public final rz4 r;

    public qz4(rz4 rz4Var, nvb nvbVar) {
        super(nvbVar);
        this.r = rz4Var;
    }

    @Override
    public final void E() {
        String M0;
        rz4 rz4Var = this.r;
        String str = rz4Var.R1;
        if ((str == null || str.isEmpty()) && rz4Var.O1.to_id == -1) {
            M0 = fg6.M0(2131753320, null);
        } else {
            M0 = fg6.M0(2131753319, null);
        }
        new h41(rz4Var.c, rz4Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        rz4 rz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = rz4Var.O1;
        e eVar = rz4Var.n1;
        rz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(gw1.ga(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(gw1.ga(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -ai3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new gw1(bundle));
        }
    }
}
