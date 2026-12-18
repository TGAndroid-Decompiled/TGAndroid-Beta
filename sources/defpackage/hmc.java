package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class hmc extends rmc {
    public final Runnable S1;

    public hmc(Activity activity, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, inputPeer, i, z, null);
        this.S1 = runnable;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
