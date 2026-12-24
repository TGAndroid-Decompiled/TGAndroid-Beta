package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class co4 extends ao4 {
    public final do4 I;

    public co4(do4 do4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = do4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
