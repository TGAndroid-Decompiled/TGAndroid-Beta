package defpackage;

import android.media.VolumeProvider;
public final class ixf extends VolumeProvider {
    public final o04 a;

    public ixf(o04 o04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = o04Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        o04 o04Var = this.a;
        ((t45) ((oh2) o04Var.f).d).a.post(new r45(o04Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        o04 o04Var = this.a;
        ((t45) ((oh2) o04Var.f).d).a.post(new r45(o04Var, i, (byte) 0));
    }
}
