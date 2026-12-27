package defpackage;

import android.media.VolumeProvider;
public final class ave extends VolumeProvider {
    public final l54 a;

    public ave(l54 l54Var, int i, int i2, int i3) {
        super(i, i2, i3);
        this.a = l54Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        l54 l54Var = this.a;
        ((pb5) ((t63) l54Var.f).d).a.post(new nb5(l54Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        l54 l54Var = this.a;
        ((pb5) ((t63) l54Var.f).d).a.post(new nb5(l54Var, i, (byte) 0));
    }
}
