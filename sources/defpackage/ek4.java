package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ek4 extends ck4 {
    public final fk4 I;

    public ek4(fk4 fk4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.I = fk4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.I.e.z0(tL_exportedChatlistInvite);
    }
}
