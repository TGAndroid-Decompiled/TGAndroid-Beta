package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class hh4 extends fh4 {
    public final ih4 F;

    public hh4(ih4 ih4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = ih4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
