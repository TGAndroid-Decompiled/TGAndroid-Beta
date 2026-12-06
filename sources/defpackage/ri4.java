package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ri4 extends pi4 {
    public final si4 F;

    public ri4(si4 si4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = si4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
