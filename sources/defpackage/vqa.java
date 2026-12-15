package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vqa extends una {
    public final e Q2;

    public vqa(Context context, String str, String str2, ayb aybVar, e eVar) {
        super(context, null, str, false, str2, false, aybVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new jy8(this.Q2, uo6Var, i, (byte) 12), 100L);
    }
}
