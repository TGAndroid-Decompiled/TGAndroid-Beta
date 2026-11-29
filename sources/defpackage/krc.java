package defpackage;

import android.media.VolumeProvider;
public final class krc extends VolumeProvider {
    public final tz3 a;

    public krc(tz3 tz3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = tz3Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        tz3 tz3Var = this.a;
        ((t15) ((wn3) tz3Var.f).d).a.post(new r15(tz3Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        tz3 tz3Var = this.a;
        ((t15) ((wn3) tz3Var.f).d).a.post(new r15(tz3Var, i, (byte) 0));
    }
}
