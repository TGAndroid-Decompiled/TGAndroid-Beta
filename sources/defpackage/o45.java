package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o45 extends n45 {
    public final p45 r;

    public o45(p45 p45Var, f6c f6cVar) {
        super(f6cVar);
        this.r = p45Var;
    }

    @Override
    public final void E() {
        String M0;
        p45 p45Var = this.r;
        String str = p45Var.U1;
        if ((str == null || str.isEmpty()) && p45Var.R1.to_id == -1) {
            M0 = on6.M0(2131753321, null);
        } else {
            M0 = on6.M0(2131753320, null);
        }
        new d51(p45Var.c, p45Var.K0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        p45 p45Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = p45Var.R1;
        e eVar = p45Var.q1;
        p45Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(zw1.ka(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(zw1.ka(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -gl3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new zw1(bundle));
        }
    }
}
