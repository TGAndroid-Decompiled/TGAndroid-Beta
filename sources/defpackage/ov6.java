package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class ov6 extends PhoneStateListener {
    public final MediaController a;

    public ov6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        nm.h3(new l23(this, i, (byte) 23));
    }
}
