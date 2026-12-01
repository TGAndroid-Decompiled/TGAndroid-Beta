package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ih4 extends gh4 {
    public final jh4 F;

    public ih4(jh4 jh4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = jh4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.q0(tL_exportedChatlistInvite);
    }
}
