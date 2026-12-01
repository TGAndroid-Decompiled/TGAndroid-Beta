package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class pa3 extends fja {
    public final qa3 Q2;

    public pa3(qa3 qa3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = qa3Var;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new fw2(this, fl6Var, i), 250L);
    }
}
