package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class a6f extends zw5 {
    public final long t2;
    public final aa2 u2;

    public a6f(aa2 aa2Var, Context context, int i, bm6 bm6Var, long j, e eVar, long j2) {
        super(context, i, bm6Var, j, eVar, null);
        this.u2 = aa2Var;
        this.t2 = j2;
    }

    @Override
    public final boolean I0() {
        iqb O0 = ((l6f) this.u2.c).getMessagesController().O0(Long.valueOf(this.t2));
        if (O0 != null && gd2.y(3, O0)) {
            return true;
        }
        return false;
    }
}
