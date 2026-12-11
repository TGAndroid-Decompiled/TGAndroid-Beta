package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
public final class b10 extends AudioDeviceCallback {
    public final d10 a;

    public b10(d10 d10Var) {
        this.a = d10Var;
    }

    @Override
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        d10 d10Var = this.a;
        if (nkc.l(audioDeviceInfoArr, (AudioDeviceInfo) d10Var.s)) {
            d10Var.s = null;
        }
        d10Var.o();
    }
}
