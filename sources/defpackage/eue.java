package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class eue extends k06 {
    public final long t2;
    public final gue u2;

    public eue(gue gueVar, Context context, int i, xo6 xo6Var, long j, e eVar, long j2) {
        super(context, i, xo6Var, j, eVar, null);
        this.u2 = gueVar;
        this.t2 = j2;
    }

    @Override
    public final boolean I0() {
        tub O0 = this.u2.b.getMessagesController().O0(Long.valueOf(this.t2));
        if (O0 != null && pe2.y(3, O0)) {
            return true;
        }
        return false;
    }
}
