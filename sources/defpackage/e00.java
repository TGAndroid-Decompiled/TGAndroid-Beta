package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class e00 extends AudioDeviceCallback {
    public final g00 a;

    public e00(g00 g00Var) {
        this.a = g00Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        g00 g00Var = this.a;
        if (ghc.l(audioDeviceInfoArr, (AudioDeviceInfo) g00Var.s)) {
            g00Var.s = null;
        }
        g00Var.o();
    }
}
