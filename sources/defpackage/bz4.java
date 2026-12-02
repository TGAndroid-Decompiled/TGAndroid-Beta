package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bz4 extends az4 {
    public final cz4 r;

    public bz4(cz4 cz4Var, stb stbVar) {
        super(stbVar);
        this.r = cz4Var;
    }

    @Override
    public final void E() {
        String M0;
        cz4 cz4Var = this.r;
        String str = cz4Var.R1;
        if ((str == null || str.isEmpty()) && cz4Var.O1.to_id == -1) {
            M0 = pf6.M0(2131753319, null);
        } else {
            M0 = pf6.M0(2131753318, null);
        }
        new b41(cz4Var.c, cz4Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        cz4 cz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = cz4Var.O1;
        e eVar = cz4Var.n1;
        cz4Var.dismiss();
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
