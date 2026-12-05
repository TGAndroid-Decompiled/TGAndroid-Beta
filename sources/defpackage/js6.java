package defpackage;

import android.telephony.PhoneStateListener;
import org.telegram.messenger.MediaController;
public final class js6 extends PhoneStateListener {
    public final MediaController a;

    public js6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void onCallStateChanged(int i, String str) {
        pl.e3(new en3(this, i, (byte) 23));
    }
}
