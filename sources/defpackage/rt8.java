package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class rt8 extends dia {
    public final st8 U2;

    public rt8(st8 st8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = st8Var;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        hl.e3(new er8(this, ik6Var, i, (byte) 14), 250L);
    }
}
