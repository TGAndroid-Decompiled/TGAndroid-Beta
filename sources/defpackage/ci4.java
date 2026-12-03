package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ci4 extends ai4 {
    public final di4 F;

    public ci4(di4 di4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = di4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.r0(tL_exportedChatlistInvite);
    }
}
