package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class jj4 extends hj4 {
    public final kj4 F;

    public jj4(kj4 kj4Var, Context context, e eVar, int i, int i2) {
        super(context, eVar, i, i2);
        this.F = kj4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        this.F.e.s0(tL_exportedChatlistInvite);
    }
}
