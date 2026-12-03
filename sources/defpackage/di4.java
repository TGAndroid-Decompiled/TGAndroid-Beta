package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class di4 extends bi4 {
    public final ei4 F;

    public di4(ei4 ei4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = ei4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
