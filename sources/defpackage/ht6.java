package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class ht6 extends PhoneStateListener {
    public final MediaController a;

    public ht6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        am.f3(new t23(this, i, (byte) 24));
    }
}
