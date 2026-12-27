package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class r7e extends a8e {
    public final bq1 S1;

    public r7e(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, r7c r7cVar, bq1 bq1Var) {
        super(activity, str, str2, null, inputPeer, i, false, r7cVar);
        this.S1 = bq1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
