package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hy4 extends gy4 {
    public final iy4 r;

    public hy4(iy4 iy4Var, ysb ysbVar) {
        super(ysbVar);
        this.r = iy4Var;
    }

    @Override
    public final void E() {
        String M0;
        iy4 iy4Var = this.r;
        String str = iy4Var.R1;
        if ((str == null || str.isEmpty()) && iy4Var.O1.to_id == -1) {
            M0 = ve6.M0(2131753319, null);
        } else {
            M0 = ve6.M0(2131753318, null);
        }
        new p31(iy4Var.c, iy4Var.H0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        iy4 iy4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = iy4Var.O1;
        e eVar = iy4Var.n1;
        iy4Var.dismiss();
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
