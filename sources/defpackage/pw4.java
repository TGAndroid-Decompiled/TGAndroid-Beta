package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pw4 extends ow4 {
    public final qw4 r;

    public pw4(qw4 qw4Var, kqb kqbVar) {
        super(kqbVar);
        this.r = qw4Var;
    }

    @Override
    public final void E() {
        String M0;
        qw4 qw4Var = this.r;
        String str = qw4Var.V1;
        if ((str == null || str.isEmpty()) && qw4Var.S1.to_id == -1) {
            M0 = sc6.M0(2131753319, null);
        } else {
            M0 = sc6.M0(2131753318, null);
        }
        new e31(qw4Var.c, qw4Var.J0).Q(2131623982, 36, M0).k(true);
    }

    @Override
    public final void F(TLObject tLObject) {
        qw4 qw4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = qw4Var.S1;
        e eVar = qw4Var.r1;
        qw4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(cv1.ga(-((TLRPC.Chat) tLObject).id));
        } else if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(cv1.ga(((TLRPC.User) tLObject).id));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -fg3.n(tL_payments_checkedGiftCode.from_id));
            bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
            eVar.presentFragment(new cv1(bundle));
        }
    }
}
