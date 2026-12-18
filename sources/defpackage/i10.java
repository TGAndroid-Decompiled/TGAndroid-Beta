package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class i10 extends AudioDeviceCallback {
    public final k10 a;

    public i10(k10 k10Var) {
        this.a = k10Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        k10 k10Var = this.a;
        if (ovc.m(audioDeviceInfoArr, (AudioDeviceInfo) k10Var.s)) {
            k10Var.s = null;
        }
        k10Var.o();
    }
}
