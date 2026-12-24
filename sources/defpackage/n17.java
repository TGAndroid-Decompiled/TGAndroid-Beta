package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class n17 extends PhoneStateListener {
    public final MediaController a;

    public n17(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        cn.g3(new n53(this, i, (byte) 23));
    }
}
