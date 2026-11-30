package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class is8 extends xga {
    public final js8 U2;

    public is8(js8 js8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = js8Var;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new wp8(this, ej6Var, i, (byte) 13), 250L);
    }
}
