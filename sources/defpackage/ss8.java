package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ss8 extends dha {
    public final ts8 U2;

    public ss8(ts8 ts8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = ts8Var;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        hm.d3(new lr8(this, zj6Var, i, (byte) 11), 250L);
    }
}
