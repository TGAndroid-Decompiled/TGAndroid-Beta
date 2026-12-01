package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class su8 extends fja {
    public final tu8 Q2;

    public su8(tu8 tu8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = tu8Var;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new fs8(this, fl6Var, i, (byte) 14), 250L);
    }
}
