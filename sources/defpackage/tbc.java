package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class tbc extends dcc {
    public final Runnable P1;

    public tbc(Activity activity, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, inputPeer, i, z, null);
        this.P1 = runnable;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.run();
    }
}
