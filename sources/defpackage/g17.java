package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class g17 extends PhoneStateListener {
    public final MediaController a;

    public g17(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        an.h3(new f53(this, i, (byte) 23));
    }
}
