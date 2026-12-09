package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class ut6 extends PhoneStateListener {
    public final MediaController a;

    public ut6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        bm.f3(new v23(this, i, (byte) 24));
    }
}
