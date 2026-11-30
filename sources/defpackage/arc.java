package defpackage;

import android.media.VolumeProvider;
public final class arc extends VolumeProvider {
    public final xy3 a;

    public arc(xy3 xy3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = xy3Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        xy3 xy3Var = this.a;
        ((x05) ((zm3) xy3Var.f).d).a.post(new v05(xy3Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        xy3 xy3Var = this.a;
        ((x05) ((zm3) xy3Var.f).d).a.post(new v05(xy3Var, i, (byte) 0));
    }
}
