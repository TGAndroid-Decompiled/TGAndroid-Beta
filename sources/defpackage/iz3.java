package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class iz3 extends fja {
    public final tz3 Q2;

    public iz3(tz3 tz3Var, Context context, String str, String str2, vsb vsbVar) {
        super(context, null, str, false, str2, false, vsbVar);
        this.Q2 = tz3Var;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        gl.e3(new li7(this, fl6Var, i, (byte) 23), 100L);
    }
}
