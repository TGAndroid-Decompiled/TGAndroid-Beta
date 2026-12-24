package defpackage;

import android.media.VolumeProvider;
public final class tbd extends VolumeProvider {
    public final r54 a;

    public tbd(r54 r54Var, int i, int i2, int i3) {
        super(i, i2, i3);
        this.a = r54Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        r54 r54Var = this.a;
        ((vb5) ((b73) r54Var.f).d).a.post(new tb5(r54Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        r54 r54Var = this.a;
        ((vb5) ((b73) r54Var.f).d).a.post(new tb5(r54Var, i, (byte) 0));
    }
}
