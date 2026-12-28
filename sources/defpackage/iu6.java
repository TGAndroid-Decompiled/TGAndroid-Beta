package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class iu6 extends PhoneStateListener {
    public final MediaController a;

    public iu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        nm.h3(new k23(this, i, (byte) 23));
    }
}
