package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class g9c extends p9c {
    public final no1 P1;

    public g9c(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, no1 no1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = no1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
