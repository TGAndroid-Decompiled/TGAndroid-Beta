package defpackage;

import android.media.VolumeProvider;
public final class ktc extends VolumeProvider {
    public final wz3 a;

    public ktc(wz3 wz3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = wz3Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        wz3 wz3Var = this.a;
        ((p25) ((un3) wz3Var.f).d).a.post(new n25(wz3Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        wz3 wz3Var = this.a;
        ((p25) ((un3) wz3Var.f).d).a.post(new n25(wz3Var, i, (byte) 0));
    }
}
