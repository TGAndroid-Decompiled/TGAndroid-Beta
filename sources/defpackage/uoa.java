package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uoa extends qla {
    public final e Q2;

    public uoa(Context context, String str, String str2, nvb nvbVar, e eVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        ul.f3(new j69(this.Q2, qm6Var, i, (byte) 9), 100L);
    }
}
