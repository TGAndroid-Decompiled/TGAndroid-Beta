package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cz4 extends bz4 {
    public final dz4 r;

    public cz4(dz4 dz4Var, stb stbVar) {
        super(stbVar);
        this.r = dz4Var;
    }

    @Override
    public final void E() {
        String M0;
        dz4 dz4Var = this.r;
        String str = dz4Var.R1;
        if ((str == null || str.isEmpty()) && dz4Var.O1.to_id == -1) {
            M0 = qf6.M0(2131753319, null);
        } else {
            M0 = qf6.M0(2131753318, null);
        }
        new c41(dz4Var.c, dz4Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        dz4 dz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = dz4Var.O1;
        e eVar = dz4Var.n1;
        dz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(cw1.ga(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(cw1.ga(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -vh3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new cw1(bundle));
        }
    }
}
