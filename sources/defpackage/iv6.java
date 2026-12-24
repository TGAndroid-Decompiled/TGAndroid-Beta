package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class iv6 extends PhoneStateListener {
    public final MediaController a;

    public iv6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        bm.g3(new d33(this, i, (byte) 23));
    }
}
