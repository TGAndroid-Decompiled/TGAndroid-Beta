package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ipa extends gma {
    public final e Q2;

    public ipa(Context context, String str, String str2, ewb ewbVar, e eVar) {
        super(context, null, str, false, str2, false, ewbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        am.g3(new hz8(this.Q2, vn6Var, i, (byte) 11), 100L);
    }
}
