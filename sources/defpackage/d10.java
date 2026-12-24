package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class d10 extends AudioDeviceCallback {
    public final f10 a;

    public d10(f10 f10Var) {
        this.a = f10Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        f10 f10Var = this.a;
        if (spc.l(audioDeviceInfoArr, (AudioDeviceInfo) f10Var.s)) {
            f10Var.s = null;
        }
        f10Var.o();
    }
}
