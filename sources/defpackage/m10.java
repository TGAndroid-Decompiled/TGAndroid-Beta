package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class m10 extends AudioDeviceCallback {
    public final o10 a;

    public m10(o10 o10Var) {
        this.a = o10Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.q();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        o10 o10Var = this.a;
        if (pjf.m(audioDeviceInfoArr, (AudioDeviceInfo) o10Var.s)) {
            o10Var.s = null;
        }
        o10Var.q();
    }
}
