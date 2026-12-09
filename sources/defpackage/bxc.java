package defpackage;

import android.media.VolumeProvider;
public final class bxc extends VolumeProvider {
    public final b14 a;

    public bxc(b14 b14Var, int i, int i2, int i3) {
        super(i, i2, i3);
        this.a = b14Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        b14 b14Var = this.a;
        ((e55) ((xo3) b14Var.f).d).a.post(new c55(b14Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        b14 b14Var = this.a;
        ((e55) ((xo3) b14Var.f).d).a.post(new c55(b14Var, i, (byte) 0));
    }
}
