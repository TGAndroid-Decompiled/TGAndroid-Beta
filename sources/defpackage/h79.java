package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class h79 extends bxa {
    public final i79 T2;

    public h79(i79 i79Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = i79Var;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        an.i3(new g49(this, fv6Var, i, (byte) 16), 250L);
    }
}
