package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class hxe extends l06 {
    public final long t2;
    public final jxe u2;

    public hxe(jxe jxeVar, Context context, int i, sp6 sp6Var, long j, e eVar, long j2) {
        super(context, i, sp6Var, j, eVar, null);
        this.u2 = jxeVar;
        this.t2 = j2;
    }

    @Override
    public final boolean I0() {
        bxb O0 = this.u2.b.getMessagesController().O0(Long.valueOf(this.t2));
        if (O0 != null && qe2.y(3, O0)) {
            return true;
        }
        return false;
    }
}
