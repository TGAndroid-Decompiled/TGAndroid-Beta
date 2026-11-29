package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class j6c extends s6c {
    public final go1 T1;

    public j6c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, go1 go1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.T1 = go1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T1.run();
    }
}
