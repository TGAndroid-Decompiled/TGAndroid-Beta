package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ao4 extends yn4 {
    public final bo4 I;

    public ao4(bo4 bo4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = bo4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
