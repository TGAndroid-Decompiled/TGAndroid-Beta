package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kma extends ija {
    public final e Q2;

    public kma(Context context, String str, String str2, ysb ysbVar, e eVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        gl.e3(new q79(this.Q2, gl6Var, i, (byte) 8), 100L);
    }
}
