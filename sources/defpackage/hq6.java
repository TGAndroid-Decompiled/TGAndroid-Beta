package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class hq6 extends PhoneStateListener {
    public final MediaController a;

    public hq6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        hl.d3(new tl3(this, i, (byte) 22));
    }
}
