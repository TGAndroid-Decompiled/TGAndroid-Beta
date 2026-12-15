package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class b14 extends una {
    public final m14 Q2;

    public b14(m14 m14Var, Context context, String str, String str2, ayb aybVar) {
        super(context, null, str, false, str2, false, aybVar);
        this.Q2 = m14Var;
    }

    @Override
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new ql7(this, uo6Var, i, (byte) 23), 100L);
    }
}
