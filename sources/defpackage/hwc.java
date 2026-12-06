package defpackage;

import android.media.VolumeProvider;
public final class hwc extends VolumeProvider {
    public final w04 a;

    public hwc(w04 w04Var, int i, int i2, int i3) {
        super(i, i2, i3);
        this.a = w04Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        w04 w04Var = this.a;
        ((z35) ((uo3) w04Var.f).d).a.post(new x35(w04Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        w04 w04Var = this.a;
        ((z35) ((uo3) w04Var.f).d).a.post(new x35(w04Var, i, (byte) 0));
    }
}
