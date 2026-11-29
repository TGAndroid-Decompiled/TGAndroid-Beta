package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kx4 extends jx4 {
    public final lx4 r;

    public kx4(lx4 lx4Var, wqb wqbVar) {
        super(wqbVar);
        this.r = lx4Var;
    }

    @Override
    public final void E() {
        String M0;
        lx4 lx4Var = this.r;
        String str = lx4Var.V1;
        if ((str == null || str.isEmpty()) && lx4Var.S1.to_id == -1) {
            M0 = nd6.M0(2131753295, null);
        } else {
            M0 = nd6.M0(2131753294, null);
        }
        new d41(lx4Var.c, lx4Var.J0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        lx4 lx4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = lx4Var.S1;
        e eVar = lx4Var.r1;
        lx4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(zv1.ha(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(zv1.ha(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -fh3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new zv1(bundle));
        }
    }
}
