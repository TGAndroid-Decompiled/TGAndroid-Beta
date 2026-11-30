package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class s93 extends xga {
    public final t93 U2;

    public s93(t93 t93Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = t93Var;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new kv2(this, ej6Var, i), 250L);
    }
}
