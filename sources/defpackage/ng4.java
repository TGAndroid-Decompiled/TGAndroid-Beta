package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ng4 extends lg4 {
    public final og4 F;

    public ng4(og4 og4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = og4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
