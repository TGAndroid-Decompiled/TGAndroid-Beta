package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class r10 extends AudioDeviceCallback {
    public final t10 a;

    public r10(t10 t10Var) {
        this.a = t10Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.q();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        t10 t10Var = this.a;
        if (t7f.m(audioDeviceInfoArr, (AudioDeviceInfo) t10Var.s)) {
            t10Var.s = null;
        }
        t10Var.q();
    }
}
