package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class r00 extends AudioDeviceCallback {
    public final t00 a;

    public r00(t00 t00Var) {
        this.a = t00Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        t00 t00Var = this.a;
        if (gic.l(audioDeviceInfoArr, (AudioDeviceInfo) t00Var.s)) {
            t00Var.s = null;
        }
        t00Var.o();
    }
}
