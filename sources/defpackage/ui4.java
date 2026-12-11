package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ui4 extends si4 {
    public final vi4 F;

    public ui4(vi4 vi4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = vi4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.s0(tL_exportedChatlistInvite);
    }
}
