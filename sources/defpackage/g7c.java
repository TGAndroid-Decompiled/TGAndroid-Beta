package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class g7c extends p7c {
    public final in1 T1;

    public g7c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, in1 in1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.T1 = in1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T1.run();
    }
}
