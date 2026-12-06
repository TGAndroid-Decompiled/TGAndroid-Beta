package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class ps6 extends PhoneStateListener {
    public final MediaController a;

    public ps6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        ul.e3(new kn3(this, i, (byte) 23));
    }
}
