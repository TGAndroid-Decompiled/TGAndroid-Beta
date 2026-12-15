package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class cu6 extends PhoneStateListener {
    public final MediaController a;

    public cu6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        bm.f3(new f33(this, i, (byte) 24));
    }
}
