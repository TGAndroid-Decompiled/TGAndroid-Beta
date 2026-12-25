package defpackage;

import android.media.VolumeProvider;
public final class iad extends VolumeProvider {
    public final p54 a;

    public iad(p54 p54Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = p54Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        p54 p54Var = this.a;
        ((sb5) ((z63) p54Var.f).d).a.post(new qb5(p54Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        p54 p54Var = this.a;
        ((sb5) ((z63) p54Var.f).d).a.post(new qb5(p54Var, i, (byte) 0));
    }
}
