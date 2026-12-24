package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class i20 extends AudioDeviceCallback {
    public final k20 a;

    public i20(k20 k20Var) {
        this.a = k20Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.p();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        k20 k20Var = this.a;
        if (ayc.m(audioDeviceInfoArr, (AudioDeviceInfo) k20Var.s)) {
            k20Var.s = null;
        }
        k20Var.p();
    }
}
