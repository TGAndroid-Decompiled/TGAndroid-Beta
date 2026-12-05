package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ni4 extends li4 {
    public final oi4 F;

    public ni4(oi4 oi4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = oi4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
