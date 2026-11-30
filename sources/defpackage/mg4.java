package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class mg4 extends kg4 {
    public final ng4 F;

    public mg4(ng4 ng4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = ng4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.q0(tL_exportedChatlistInvite);
    }
}
