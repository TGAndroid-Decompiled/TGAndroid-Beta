package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ij4 extends gj4 {
    public final jj4 F;

    public ij4(jj4 jj4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = jj4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.s0(tL_exportedChatlistInvite);
    }
}
