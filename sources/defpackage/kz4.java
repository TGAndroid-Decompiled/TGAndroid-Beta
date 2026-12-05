package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kz4 extends jz4 {
    public final lz4 r;

    public kz4(lz4 lz4Var, hvb hvbVar) {
        super(hvbVar);
        this.r = lz4Var;
    }

    @Override
    public final void E() {
        String M0;
        lz4 lz4Var = this.r;
        String str = lz4Var.R1;
        if ((str == null || str.isEmpty()) && lz4Var.O1.to_id == -1) {
            M0 = ag6.M0(2131753319, null);
        } else {
            M0 = ag6.M0(2131753318, null);
        }
        new c41(lz4Var.c, lz4Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        lz4 lz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = lz4Var.O1;
        e eVar = lz4Var.n1;
        lz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(bw1.ga(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(bw1.ga(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -uh3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new bw1(bundle));
        }
    }
}
