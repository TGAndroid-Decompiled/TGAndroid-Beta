package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class rr6 extends PhoneStateListener {
    public final MediaController a;

    public rr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        pm.h3(new w03(this, i, (byte) 23));
    }
}
