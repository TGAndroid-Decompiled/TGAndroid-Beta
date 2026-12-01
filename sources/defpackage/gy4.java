package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gy4 extends fy4 {
    public final hy4 r;

    public gy4(hy4 hy4Var, vsb vsbVar) {
        super(vsbVar);
        this.r = hy4Var;
    }

    @Override
    public final void E() {
        String M0;
        hy4 hy4Var = this.r;
        String str = hy4Var.R1;
        if ((str == null || str.isEmpty()) && hy4Var.O1.to_id == -1) {
            M0 = ue6.M0(2131753319, null);
        } else {
            M0 = ue6.M0(2131753318, null);
        }
        new p31(hy4Var.c, hy4Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        hy4 hy4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = hy4Var.O1;
        e eVar = hy4Var.n1;
        hy4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(ov1.fa(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(ov1.fa(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -bh3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new ov1(bundle));
        }
    }
}
