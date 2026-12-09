package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class vi4 extends ti4 {
    public final wi4 F;

    public vi4(wi4 wi4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = wi4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
