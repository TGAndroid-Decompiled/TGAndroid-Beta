package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class jz3 extends ija {
    public final uz3 Q2;

    public jz3(uz3 uz3Var, Context context, String str, String str2, ysb ysbVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.Q2 = uz3Var;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        gl.e3(new mi7(this, gl6Var, i, (byte) 23), 100L);
    }
}
