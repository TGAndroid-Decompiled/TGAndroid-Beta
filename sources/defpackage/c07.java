package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class c07 extends PhoneStateListener {
    public final MediaController a;

    public c07(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        cm.f3(new k43(this, i, (byte) 24));
    }
}
