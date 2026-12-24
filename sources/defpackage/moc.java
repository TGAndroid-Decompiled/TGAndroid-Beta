package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class moc extends voc {
    public final hq1 S1;

    public moc(Activity activity, String str, String str2, TLRPC.InputPeer inputPeer, int i, TL_iv.RichMessage richMessage, hq1 hq1Var) {
        super(activity, str, str2, null, inputPeer, i, false, richMessage);
        this.S1 = hq1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
