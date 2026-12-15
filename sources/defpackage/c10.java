package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class c10 extends AudioDeviceCallback {
    public final e10 a;

    public c10(e10 e10Var) {
        this.a = e10Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        e10 e10Var = this.a;
        if (smc.l(audioDeviceInfoArr, (AudioDeviceInfo) e10Var.s)) {
            e10Var.s = null;
        }
        e10Var.o();
    }
}
