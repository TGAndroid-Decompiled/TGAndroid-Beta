package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class obc extends xbc {
    public final po1 P1;

    public obc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, po1 po1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.P1 = po1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
