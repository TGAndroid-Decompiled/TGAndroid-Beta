package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class g20 extends AudioDeviceCallback {
    public final i20 a;

    public g20(i20 i20Var) {
        this.a = i20Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.q();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        i20 i20Var = this.a;
        if (ghe.m(audioDeviceInfoArr, (AudioDeviceInfo) i20Var.s)) {
            i20Var.s = null;
        }
        i20Var.q();
    }
}
