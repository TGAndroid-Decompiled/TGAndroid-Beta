package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class gj4 extends ej4 {
    public final hj4 F;

    public gj4(hj4 hj4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = hj4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.s0(tL_exportedChatlistInvite);
    }
}
