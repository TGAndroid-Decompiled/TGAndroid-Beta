package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class vn4 extends tn4 {
    public final wn4 I;

    public vn4(wn4 wn4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = wn4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
