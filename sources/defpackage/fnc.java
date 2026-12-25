package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class fnc extends onc {
    public final fq1 S1;

    public fnc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, fq1 fq1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.S1 = fq1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
