package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class l8c extends u8c {
    public final un1 P1;

    public l8c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, un1 un1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = un1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
